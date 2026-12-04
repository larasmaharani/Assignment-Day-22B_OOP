package org.example.evcharging;

public class Main {
    public static void main(String[] args) {
        EVChargingStation station =
                new EVChargingStation("FAST-EV-01", 100.0);

        System.out.println(station.startCharging(120.0));
        System.out.println(station.startCharging(60.0));
        System.out.println(station.getCurrentPowerKw());

        System.out.println(station.stopCharging());
        System.out.println(station.getCurrentPowerKw());

        System.out.println(station.startCharging(80.0));

        station.setActive(false);

        System.out.println(station.getCurrentPowerKw());
        System.out.println(station.startCharging(50.0));

    }
}
