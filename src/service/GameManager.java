package service;

import enums.GoodsType;
import model.City;
import model.Event;
import model.Goods;
import model.Route;
import model.Trader;
import repository.CityRepository;
import repository.EventRepository;
import repository.GoodsRepository;
import util.FillUtil;
import util.RandomGenerator;

import java.util.Random;

public class GameManager {
    private Random random = new Random();

    public void startSimulation() {
        CityRepository cityRepository = new CityRepository();
        EventRepository eventRepository = new EventRepository();
        GoodsRepository goodsRepository = new GoodsRepository();

        FillUtil.fillCities(cityRepository);
        FillUtil.fillEvents(eventRepository);

        RandomGenerator randomGenerator = new RandomGenerator(cityRepository, eventRepository, goodsRepository);

        int cartCapacity = 25;
        double startMoney = random.nextInt(61) + 60; // от 60 до 120 монет
        int baseSpeed = 3; // базовая скорость 3 лиги/день по рекомендации преподавателя

        Trader trader = new Trader(cartCapacity, startMoney, baseSpeed);

        System.out.println("==========================================");
        System.out.println("        СИМУЛЯТОР ТОРГОВЦА: СТАРТ");
        System.out.println("==========================================");
        System.out.printf("Начальный капитал: %.2f монет | Вместимость телеги: %d ед. | Базовая скорость: %d лиг/день%n",
                trader.getInitialMoney(), trader.getMaxCapacity(), trader.getBaseSpeed());

        buyInitialGoods(trader);

        City startCity = randomGenerator.getRandomCity();
        City destinationCity = randomGenerator.getRandomCity();
        while (destinationCity.getName().equals(startCity.getName()) && cityRepository.getAllCities().size() > 1) {
            destinationCity = randomGenerator.getRandomCity();
        }
        int distance = randomGenerator.getRandomDistance();

        Route route = new Route(startCity, destinationCity, distance);

        System.out.println("\n--- МАРШРУТ ---");
        System.out.println("Город отправления: " + route.getStartCity().getName());
        System.out.println("Город назначения:  " + route.getDestinationCity().getName());
        System.out.println("Общее расстояние:  " + route.getTotalDistance() + " лиг");
        System.out.println("------------------------------------------");

        MovementManager movementManager = new MovementManager();
        EventManager eventManager = new EventManager(movementManager);

        int day = 1;
        while (true) {
            if (route.isDestinationReached()) {
                break;
            }

            System.out.println("\nДень #" + day + " (Из " + route.getStartCity().getName()
                    + " в " + route.getDestinationCity().getName() + ")");

            Event todayEvent = randomGenerator.getRandomEvent();
            System.out.println("Событие дня: " + todayEvent.getEventName() + " — " + todayEvent.getEventDescription());

            eventManager.processEvent(todayEvent, trader, route);

            System.out.printf("Статус: пройдено %d / %d лиг (осталось %d лиг) | Деньги: %.2f монет | Товаров в телеге: %d%n",
                    route.getTraveledDistance(),
                    route.getTotalDistance(),
                    route.getRemainingDistance(),
                    trader.getMoney(),
                    trader.getCart().size());

            day++;
        }

        finishJourney(trader, route);
    }

    private void buyInitialGoods(Trader trader) {
        System.out.println("\n--- ЗАКУПКА ТОВАРОВ В СТАРТОВОМ ГОРОДЕ ---");
        GoodsType[] types = GoodsType.values();
        int failedAttempts = 0;

        while (failedAttempts < 20) {
            GoodsType randomType = types[random.nextInt(types.length)];
            int weight = random.nextInt(5) + 2; // вес от 2 до 6
            int price = random.nextInt(randomType.getMaxFirstPrice() - randomType.getMinFirstPrice() + 1)
                    + randomType.getMinFirstPrice();

            Goods goods = new Goods(randomType, weight, price);
            if (trader.buyGoods(goods)) {
                System.out.printf("Куплено: %-12s | вес: %d | цена: %d монет%n",
                        randomType.getName(), weight, price);
                failedAttempts = 0;
            } else {
                failedAttempts++;
            }
        }

        System.out.printf("Закупка завершена! Загружено: %d / %d ед. | Остаток денег: %.2f монет%n",
                trader.getCurrentWeight(), trader.getMaxCapacity(), trader.getMoney());
    }

    private void finishJourney(Trader trader, Route route) {
        System.out.println("\n==========================================");
        System.out.println("   ПРИБЫТИЕ В ГОРОД " + route.getDestinationCity().getName().toUpperCase() + "!");
        System.out.println("==========================================");

        if (trader.getCart().isEmpty()) {
            System.out.println("Телега пуста — продавать нечего.");
        } else {
            System.out.println("Продажа привезённых товаров:");
            for (Goods goods : trader.getCart()) {
                double sellPrice = goods.getValue();
                trader.addMoney(sellPrice);
                System.out.printf("- %-12s | закупочная: %d | качество: %-20s (x%.2f) | продано за: %.2f монет%n",
                        goods.getType().getName(),
                        goods.getStartPrice(),
                        goods.getQuality().getTitle(),
                        goods.getQuality().getCoefficient(),
                        sellPrice);
            }
            trader.getCart().clear();
        }

        double profit = trader.getMoney() - trader.getInitialMoney();
        System.out.println("------------------------------------------");
        System.out.printf("Начальный капитал: %.2f монет%n", trader.getInitialMoney());
        System.out.printf("Итоговый капитал:  %.2f монет%n", trader.getMoney());
        if (profit > 0) {
            System.out.printf("ИТОГ: Торговец получил ПРИБЫЛЬ +%.2f монет!%n", profit);
        } else if (profit < 0) {
            System.out.printf("ИТОГ: Торговец ушёл в УБЫТОК %.2f монет.%n", profit);
        } else {
            System.out.println("ИТОГ: Торговец вышел в ноль.");
        }
        System.out.println("==========================================");
    }
}
