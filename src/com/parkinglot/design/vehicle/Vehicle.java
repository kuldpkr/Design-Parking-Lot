package com.parkinglot.design.vehicle;

import com.parkinglot.design.ParkingSpot;
import com.parkinglot.design.SpotSize;

public class Vehicle {
    private final String name;
    protected final SpotSize[] validSpotSizes;
    private ParkingSpot vehicleSpot;

    public Vehicle(String name, SpotSize[] validSpotSizes) {
        this.name = name;
        this.validSpotSizes = validSpotSizes;
    }
    public SpotSize[] getValidSpotSizes() {
        return validSpotSizes;
    }

    public String getName(){
        return name;
    }

    public ParkingSpot getVehicleSpot(){
        return vehicleSpot;
    }

    public void setVehicleSpot(ParkingSpot vehicleSpot){
        this.vehicleSpot = vehicleSpot;
    }
}
