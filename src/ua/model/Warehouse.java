package ua.model;

import ua.util.Utils;

import java.util.Objects;

public class Warehouse {
    private String name;
    private String location;

    public Warehouse(String name, String location){
        setName(name);
        setLocation(location);
    }

    public static Warehouse createWarehouse(String name, String location){
        return new Warehouse(name, location);
    }



    public String getName() {
        return name;
    }

    public void setName(String name) {
        if(!Utils.checkString(name))
            throw new IllegalArgumentException("Incorrect name");
        this.name = name;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        if(!Utils.checkString(location))
            throw new IllegalArgumentException("Incorrect location");
        this.location = location;
    }

    @Override
    public String toString() {
        return "Warehouse{" +
                "name='" + name + '\'' +
                ", location='" + location + '\'' +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Warehouse warehouse = (Warehouse) o;
        return Objects.equals(name, warehouse.name) && Objects.equals(location, warehouse.location);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, location);
    }
}
