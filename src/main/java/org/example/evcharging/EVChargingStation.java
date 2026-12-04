package org.example.evcharging;

public class EVChargingStation {
    private String stationId;
    private double maxCapacityKw;
    private double currentPowerKw;
    private boolean isActive;

//    Constuctor
    public EVChargingStation(String stationId, double maxCapacityKw) {
        if (stationId == null || stationId.trim().isEmpty()) {
            this.stationId = "STATION-001";
        } else {
            this.stationId = stationId;
        }

        if (maxCapacityKw <= 0.0) {
            this.maxCapacityKw = 50.0;
        } else {
            this.maxCapacityKw = maxCapacityKw;
        }

        this.currentPowerKw = 0.0;
        this.isActive = true;
    }

//    Getter
    public String getStationId() {
        return stationId;
    }

    public  double getMaxCapacityKw() {
        return maxCapacityKw;
    }

    public double getCurrentPowerKw() {
        return currentPowerKw;
    }

    public boolean isActive() {
        return isActive;
    }

//    Setter
    public void setActive(boolean active) {
        this.isActive = active;

        if (active == false) {
            this.currentPowerKw = 0.0;
        }
    }

//    Start Charging
    public boolean startCharging(double requestedKw) {
        if (isActive && requestedKw > 0.0 && requestedKw <= maxCapacityKw) {
            this.currentPowerKw = requestedKw;
            return true;
        }
        return false;
    }

//    Stop Charging
    public double stopCharging() {
        double stopped = currentPowerKw;
        currentPowerKw = 0.0;
        return stopped;
    }
}
