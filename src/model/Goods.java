package model;

import enums.GoodsType;
import enums.Quality;
import state.GoodsState;

public class Goods {
    private GoodsType type;
    private int weight;
    private int startPrice;
    private GoodsState state = GoodsState.of(Quality.NORMAL);

    public Goods(GoodsType type, int weight, int startPrice) {
        this.type = type;
        this.weight = weight;
        this.startPrice = startPrice;
    }

    public GoodsType getType() {
        return type;
    }

    public int getWeight() {
        return weight;
    }

    public int getStartPrice() {
        return startPrice;
    }

    public GoodsState getState() {
        return state;
    }

    public Quality getQuality(){
        return state.getQuality();
    }

    public boolean worsen(){
        Quality before = state.getQuality();
        state = state.worsen();
        return before != state.getQuality();
    }

    public double getValue(){
        return startPrice * state.getCoefficient();
    }

    @Override
    public String toString() {
        return "Товары:" +
                "тип товара: " + type.getName() +
                ", вес:" + weight +
                ", начальная цена: " + startPrice +
                ", качество товара: " + state.getQuality().getTitle();
    }
}
