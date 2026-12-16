package state;

import enums.Quality;

public class NormalState implements GoodsState{
    private Quality quality;

    public NormalState(Quality quality) {
        this.quality = quality;
    }


    @Override
    public Quality getQuality() {
        return quality;
    }

    @Override
    public String getLabel() {
        return "Среднее";
    }

    @Override
    public double getCoefficient() {
        return quality.getCoefficient();
    }

    @Override
    public GoodsState worsen() {
        return new BadState(quality.worse());
    }
}
