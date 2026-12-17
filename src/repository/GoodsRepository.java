package repository;

import model.Goods;
import java.util.ArrayList;

public class GoodsRepository {

    private ArrayList<Goods> goods = new ArrayList<>();

    public void addGoods(Goods item) {
        try {
            if (item == null) {
                throw new IllegalArgumentException("Товар не может быть пустым");
            }

            goods.add(item);

        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка при добавлении товара: " + e.getMessage());
        }
    }

    public void removeGoods(Goods item) {
        try {
            if (item == null) {
                throw new IllegalArgumentException("Товар не может быть пустым");
            }

            if (!goods.remove(item)) {
                throw new IllegalArgumentException("Такой товар не найден");
            }

        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка при удалении товара: " + e.getMessage());
        }
    }

    public Goods findGoods(String goodsName) {
        try {
            if (goodsName == null || goodsName.isBlank()) {
                throw new IllegalArgumentException("Название товара не может быть пустым");
            }

            for (Goods item : goods) {
                if (item.getType().getName().equalsIgnoreCase(goodsName)) {
                    return item;
                }
            }

            throw new IllegalArgumentException("Товар не найден: " + goodsName);

        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка при поиске товара: " + e.getMessage());
            return null;
        }
    }

    public ArrayList<Goods> getAllGoods() {
        return new ArrayList<>(goods);
    }
}