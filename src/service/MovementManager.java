package service;

import model.Route;
import model.Trader;

public class MovementManager {
    private static final int MAX_SPEED = 5;

    public int moveNormalDay(Trader trader, Route route) {
        int distance = trader.getBaseSpeed();
        route.addDistance(distance);
        return distance;
    }

    public int moveWithSpeedModifier(Trader trader, Route route, int speedModifier) {
        int speed = trader.getBaseSpeed() + speedModifier;
        if (speed < 0) {
            speed = 0;
        }
        if (speed > MAX_SPEED) {
            speed = MAX_SPEED;
        }
        route.addDistance(speed);
        return speed;
    }

    public int moveWithShortcut(Trader trader, Route route, int extraLeagues) {
        int distance = trader.getBaseSpeed() + extraLeagues;
        route.addDistance(distance);
        return distance;
    }
}
