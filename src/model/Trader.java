package model;

import java.util.ArrayList;
import java.util.List;

public class Trader {
    private int maxCapacity;
    private int currentWeight;
    private double money;
    private double initialMoney;
    private int baseSpeed;
    private List<Goods> cart;

    public Trader(int maxCapacity, double money, int baseSpeed) {
        this.maxCapacity = maxCapacity;
        this.currentWeight = 0;
        this.money = money;
        this.initialMoney = money;
        this.baseSpeed = baseSpeed;
        this.cart = new ArrayList<>();
    }

    public boolean canAddGoods(Goods goods) {
        return goods != null
                && (currentWeight + goods.getWeight() <= maxCapacity)
                && (money >= goods.getStartPrice());
    }

    public boolean buyGoods(Goods goods) {
        if (canAddGoods(goods)) {
            cart.add(goods);
            currentWeight += goods.getWeight();
            money -= goods.getStartPrice();
            return true;
        }
        return false;
    }

    public void removeGoods(Goods goods) {
        if (cart.remove(goods)) {
            currentWeight -= goods.getWeight();
        }
    }

    public void addMoney(double amount) {
        this.money += amount;
    }

    public void spendMoney(double amount) {
        this.money = Math.max(0, this.money - amount);
    }

    public int getMaxCapacity() {
        return maxCapacity;
    }

    public int getCurrentWeight() {
        return currentWeight;
    }

    public double getMoney() {
        return money;
    }

    public double getInitialMoney() {
        return initialMoney;
    }

    public int getBaseSpeed() {
        return baseSpeed;
    }

    public List<Goods> getCart() {
        return cart;
    }
}
