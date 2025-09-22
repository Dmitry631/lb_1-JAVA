package ua.main;

import ua.model.*;

public class Main {
    public static void main(String[] argv){
//        Vehicle obj = new Vehicle("AE0606EA", "Scania", 3);
//        Driver obj = new Driver("Dmitry", "Rodenko", "qwety");
//        Route obj1 = new Route("KR", "CH", 867);
//        Shipment o = new Shipment(obj, obj1, "cargo", "20.03.2025");
        Warehouse obj = new Warehouse("WAREHOUSE", "KOL125");
        System.out.println(obj.toString());
    }
}
