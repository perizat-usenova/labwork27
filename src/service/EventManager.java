package service;

import enums.GoodsType;
import model.Event;
import model.Goods;
import model.Route;
import model.Trader;

import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;

public class EventManager {
    private Random random = new Random();
    private MovementManager movementManager;

    public EventManager(MovementManager movementManager) {
        this.movementManager = movementManager;
    }

    public void processEvent(Event event, Trader trader, Route route) {
        Map<String, Runnable> eventHandlers = new HashMap<>();

        eventHandlers.put("Обычный день", () -> {
            int moved = movementManager.moveNormalDay(trader, route);
            System.out.println("   -> Торговец спокойно едет дальше. Пройдено: " + moved + " лиг.");
        });

        eventHandlers.put("Дождь", () -> {
            int moved = movementManager.moveWithSpeedModifier(trader, route, -2);
            System.out.println("   -> Дождь размыл дорогу, скорость снижена. Пройдено: " + moved + " лиг.");
            if (!trader.getCart().isEmpty() && random.nextInt(100) < 30) {
                Goods randomGoods = getRandomCartItem(trader.getCart());
                boolean worsened = randomGoods.worsen();
                if (worsened) {
                    System.out.println("   -> Из-за сырости испортился товар: " + randomGoods.getType().getName()
                            + " (новое качество: " + randomGoods.getQuality().getTitle() + ").");
                }
            }
        });

        eventHandlers.put("Гладкая дорога", () -> {
            int moved = movementManager.moveWithSpeedModifier(trader, route, 2);
            System.out.println("   -> Отличная дорога! Скорость увеличена. Пройдено: " + moved + " лиг.");
        });

        eventHandlers.put("Сломанное колесо", () -> {
            System.out.println("   -> Весь день ушёл на починку колеса. Пройдено: 0 лиг.");
        });

        eventHandlers.put("Река", () -> {
            System.out.println("   -> Целый день потрачен на поиск брода через реку. Пройдено: 0 лиг.");
        });

        eventHandlers.put("Местный житель", () -> {
            int extra = random.nextInt(4) + 3; // от 3 до 6 лиг дополнительно
            int moved = movementManager.moveWithShortcut(trader, route, extra);
            System.out.println("   -> Местный подсказал короткий путь (+" + extra + " лиг). Пройдено: " + moved + " лиг.");
        });

        eventHandlers.put("Разбойники", () -> {
            System.out.println("   -> На телегу напали разбойники!");
            if (trader.getMoney() > 0) {
                double ransom = Math.min(trader.getMoney(), Math.max(10, Math.round(trader.getMoney() * 0.3)));
                trader.spendMoney(ransom);
                System.out.printf("   -> Торговец откупился деньгами: -%.2f монет (осталось: %.2f).%n", ransom, trader.getMoney());
            } else if (!trader.getCart().isEmpty()) {
                Goods bestGoods = trader.getCart().stream()
                        .max(Comparator.comparingDouble(Goods::getValue))
                        .orElse(trader.getCart().get(0));
                trader.removeGoods(bestGoods);
                System.out.println("   -> Денег не было, разбойники забрали лучший товар: "
                        + bestGoods.getType().getName() + " (" + bestGoods.getQuality().getTitle() + ").");
            } else {
                System.out.println("   -> У торговца не оказалось ни денег, ни товаров — разбойники ушли ни с чем.");
            }
            int moved = movementManager.moveNormalDay(trader, route);
            System.out.println("   -> После встречи торговец продолжил путь. Пройдено: " + moved + " лиг.");
        });

        eventHandlers.put("Придорожная таверна", () -> {
            double foodCost = Math.min(trader.getMoney(), random.nextInt(6) + 5); // 5-10 монет за еду и ночлег
            trader.spendMoney(foodCost);
            System.out.printf("   -> Остановка в таверне на еду и ночлег (-%.2f монет).%n", foodCost);

            int tradeChoice = random.nextInt(3); // 0 - ничего, 1 - продать товар, 2 - купить товар
            if (tradeChoice == 1 && !trader.getCart().isEmpty()) {
                Goods toSell = getRandomCartItem(trader.getCart());
                double sellPrice = toSell.getValue();
                trader.removeGoods(toSell);
                trader.addMoney(sellPrice);
                System.out.printf("   -> В таверне удалось выгодно продать товар '%s' за %.2f монет!%n",
                        toSell.getType().getName(), sellPrice);
            } else if (tradeChoice == 2) {
                GoodsType[] types = GoodsType.values();
                GoodsType randomType = types[random.nextInt(types.length)];
                int weight = random.nextInt(5) + 2;
                int price = random.nextInt(randomType.getMaxFirstPrice() - randomType.getMinFirstPrice() + 1)
                        + randomType.getMinFirstPrice();
                Goods newGoods = new Goods(randomType, weight, price);
                if (trader.buyGoods(newGoods)) {
                    System.out.printf("   -> В таверне торговец докупил '%s' (вес: %d, цена: %d монет).%n",
                            randomType.getName(), weight, price);
                }
            }
        });

        eventHandlers.put("Испорченный товар", () -> {
            if (!trader.getCart().isEmpty()) {
                Goods randomGoods = getRandomCartItem(trader.getCart());
                boolean worsened = randomGoods.worsen();
                if (worsened) {
                    System.out.println("   -> Испортился один из товаров: " + randomGoods.getType().getName()
                            + " (новое качество: " + randomGoods.getQuality().getTitle() + ").");
                } else {
                    System.out.println("   -> Товар '" + randomGoods.getType().getName() + "' уже испорчен в хлам.");
                }
            } else {
                System.out.println("   -> Телега пуста, портиться нечему.");
            }
            int moved = movementManager.moveNormalDay(trader, route);
            System.out.println("   -> Пройдено за день: " + moved + " лиг.");
        });

        Runnable action = eventHandlers.getOrDefault(event.getEventName(), () -> {
            int moved = movementManager.moveNormalDay(trader, route);
            System.out.println("   -> Торговец продолжает путь. Пройдено: " + moved + " лиг.");
        });

        action.run();
    }

    private Goods getRandomCartItem(List<Goods> cart) {
        return cart.get(random.nextInt(cart.size()));
    }
}
