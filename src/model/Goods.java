package model;

import enums.GoodsType;
import enums.Quality;

public class Goods {
    private GoodsType type;
    private int weight;
    private int startPrice;
    private Quality quality = Quality.NORMAL;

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

    public Quality getQuality(){
        return quality;
    }

    public void setQuality(Quality quality){
        this.quality = quality;
    }

    public boolean worsen(){
        Quality before = quality;
        quality.worsen(this);
        return before != quality;
    }

    public double getValue(){
        return startPrice * quality.getCoefficient();
    }

    @Override
    public String toString() {
        return "Товары:" +
                "тип товара: " + type.getName() +
                ", вес: " + weight +
                ", начальная цена: " + startPrice +
                ", качество товара: " +quality.getTitle();
    }
}
