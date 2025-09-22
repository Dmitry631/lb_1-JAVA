package ua.model;

import ua.util.Utils;

import javax.swing.*;
import java.util.Objects;

public class Vehicle {
    private String licensePlate;
    private String model;
    private int capacity;

    public Vehicle(String licensePlate, String model, int capacity){
        setLicensePlate(licensePlate);
        setModel(model);
        setCapacity(capacity);
    }

    public static Vehicle createVehicle(String licensePlate, String model, int capacity){
        return new Vehicle(licensePlate, model, capacity);
    }

    public String getLicensePlate(){
        return licensePlate;
    }

    public String getModel(){
        return model;
    }

    public int getCapacity(){
        return capacity;
    }

    public void setCapacity(int capacity) {
        if(!Utils.checkNumber(capacity))
            throw new IllegalArgumentException("Capacity less zero");
        this.capacity = capacity;
    }

    public void setLicensePlate(String licensePlate) {
        if(!Utils.checkLicensePlate(licensePlate))
            throw new IllegalArgumentException("Incorrect licensePlate");
        this.licensePlate = licensePlate;
    }

    public void setModel(String model) {
        if(!Utils.checkString(model))
            throw new IllegalArgumentException("Incorrect model");
        this.model = model;
    }

    @Override
    public String toString() {
        return "Vehicle{" +
                "capacity=" + capacity +
                ", model='" + model + '\'' +
                ", licensePlate='" + licensePlate + '\'' +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Vehicle vehicle = (Vehicle) o;
        return Objects.equals(licensePlate, vehicle.licensePlate);
//        return capacity == vehicle.capacity && Objects.equals(licensePlate, vehicle.licensePlate) && Objects.equals(model, vehicle.model);
    }

    @Override
    public int hashCode() {
        return Objects.hash(licensePlate, model, capacity);
    }
}
