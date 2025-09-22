package ua.model;

import ua.util.Utils;

import java.util.Objects;

public class Route {
    private String origin;
    private String destination;
    private double distance;

    public Route(String origin, String destination, double distance){
        setOrigin(origin);
        setDestination(destination);
        setDistance(distance);
    }

    public static Route createRoute(String origin, String destination, double distance){
        return new Route(origin, destination, distance);
    }

    public void setOrigin(String origin) {
        if(!Utils.checkString(origin))
            throw new IllegalArgumentException();
        this.origin = origin;
    }

    public void setDestination(String destination) {
        if(!Utils.checkString(destination))
            throw new IllegalArgumentException();
        this.destination = destination;
    }

    public void setDistance(double distance) {
        if(!Utils.checkDistance(distance))
            throw new IllegalArgumentException();
        this.distance = distance;
    }

    public String getOrigin() {
        return origin;
    }

    public String getDestination() {
        return destination;
    }

    public double getDistance() {
        return distance;
    }

    @Override
    public String toString() {
        return "Route{" +
                "origin='" + origin + '\'' +
                ", destination='" + destination + '\'' +
                ", distance=" + distance +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Route route = (Route) o;
        return Double.compare(distance, route.distance) == 0 && Objects.equals(origin, route.origin) && Objects.equals(destination, route.destination);
    }

    @Override
    public int hashCode() {
        return Objects.hash(origin, destination, distance);
    }
}
