package com.parkinglot.design;

public class ParkingSpot {
    private int spotNumber;
    private SpotSize spotSize;
    private boolean isOccupied;

    public ParkingSpot(int spotNumber, SpotSize spotSize) {
        this.spotNumber = spotNumber;
        this.spotSize = spotSize;
        this.isOccupied = false;
    }

    public boolean isAvailable() {
        return !isOccupied;
    }

    public void occupy() {
        isOccupied = true;
    }

    public void vacate() {
        isOccupied = false;
    }

    public SpotSize getSpotSize() {
        return spotSize;
    }

    public int getSpotNumber() {
        return spotNumber;
    }
}
