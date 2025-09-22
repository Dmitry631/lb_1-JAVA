package ua.model;

import ua.util.Utils;

import java.util.Objects;

public class Shipment {
    private Vehicle vehicle;
    private Route route;
    private String cargo;
    private String shipmentDate;

    public Shipment(Vehicle vehicle, Route route, String cargo, String shipmentDate) {
        setVehicle(vehicle);
        setRoute(route);
        setCargo(cargo);
        setShipmentDate(shipmentDate);
    }

    public static Shipment createShipment(Vehicle vehicle, Route route, String cargo, String shipmentDate){
        return new Shipment(vehicle, route, cargo, shipmentDate);
    }

    public Vehicle getVehicle() {
        return vehicle;
    }

    public void setVehicle(Vehicle vehicle) {
        this.vehicle = vehicle;
    }

    public Route getRoute() {
        return route;
    }

    public void setRoute(Route route) {
        this.route = route;
    }

    public String getCargo() {
        return cargo;
    }

    public void setCargo(String cargo) {
        if(!Utils.checkString(cargo))
            throw new IllegalArgumentException("Incorrect cargo");
        this.cargo = cargo;
    }

    public String getShipmentDate() {
        return shipmentDate;
    }

    public void setShipmentDate(String shipmentDate) {
        if(!Utils.checkDate(shipmentDate))
            throw new IllegalArgumentException("Incorrect date");
        this.shipmentDate = shipmentDate;
    }

    @Override
    public String toString() {
        return "Shipment{" +
                "vehicle=" + vehicle +
                ", route=" + route +
                ", cargo='" + cargo + '\'' +
                ", shipmentDate='" + shipmentDate + '\'' +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Shipment shipment = (Shipment) o;
        return Objects.equals(vehicle, shipment.vehicle) && Objects.equals(route, shipment.route) && Objects.equals(cargo, shipment.cargo) && Objects.equals(shipmentDate, shipment.shipmentDate);
    }

    @Override
    public int hashCode() {
        return Objects.hash(vehicle, route, cargo, shipmentDate);
    }
}
