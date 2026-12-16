package state;

import enums.Quality;

public class BadState implements GoodsState{
    private Quality quality;

    public BadState(Quality quality) {
        this.quality = quality;
    }


    @Override
    public Quality getQuality() {
        return quality;
    }

    @Override
    public String getLabel() {
        return "Плохое";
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
