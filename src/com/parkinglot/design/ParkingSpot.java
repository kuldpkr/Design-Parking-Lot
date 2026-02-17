package com.parkinglot.design;

import com.parkinglot.design.vehicle.Vehicle;

public class ParkingSpot {
    private final int spotNumber;
    private final SpotSize spotSize;
    private Vehicle vehicle; // Changed from isOccupied

    public ParkingSpot(int spotNumber, SpotSize spotSize) {
        this.spotNumber = spotNumber;
        this.spotSize = spotSize;
        this.vehicle = null;
    }

    public boolean isAvailable() {
        return vehicle == null;
    }

    public void occupy(Vehicle vehicle) {
        this.vehicle = vehicle;
    }

    public void vacate() {
        this.vehicle = null;
    }

    public SpotSize getSpotSize() {
        return spotSize;
    }

    public int getSpotNumber() {
        return spotNumber;
    }

    public Vehicle getVehicle() {
        return vehicle;
    }
}
