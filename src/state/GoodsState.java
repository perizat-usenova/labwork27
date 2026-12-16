package state;

import enums.Quality;

public interface GoodsState {

    Quality getQuality();
    String getLabel();
    double getCoefficient();
    GoodsState worsen();


    static GoodsState of(Quality quality){
        double c = quality.getCoefficient();
        if(c >= 0.9) return new GoodState(quality);
        if(c >= 0.5) return new NormalState(quality);
        return new BadState(quality);
    }
}
