package model;

public class Route {
    private City startCity;
    private City destinationCity;
    private int totalDistance;
    private int traveledDistance;

    public Route(City startCity, City destinationCity, int totalDistance) {
        this.startCity = startCity;
        this.destinationCity = destinationCity;
        this.totalDistance = totalDistance;
        this.traveledDistance = 0;
    }

    public void addDistance(int distance) {
        this.traveledDistance += Math.max(0, distance);
    }

    public boolean isDestinationReached() {
        return traveledDistance >= totalDistance;
    }

    public int getRemainingDistance() {
        return Math.max(0, totalDistance - traveledDistance);
    }

    public City getStartCity() {
        return startCity;
    }

    public City getDestinationCity() {
        return destinationCity;
    }

    public int getTotalDistance() {
        return totalDistance;
    }

    public int getTraveledDistance() {
        return traveledDistance;
    }
}
