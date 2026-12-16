package state;

import enums.Quality;

public class GoodState implements GoodsState{
    private Quality quality;

    public GoodState(Quality quality) {
        this.quality = quality;
    }

    @Override
    public Quality getQuality() {
        return quality;
    }

    @Override
    public String getLabel() {
        return "Хорошее";
    }

    @Override
    public double getCoefficient() {
        return quality.getCoefficient();
    }

    @Override
    public GoodsState worsen() {
        Quality next = quality.worse();
        if (next == Quality.SLIGHTLY_SPOILED){
            return new GoodState(next);
        }return new NormalState(next);
    }
}
