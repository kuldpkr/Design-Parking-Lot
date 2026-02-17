package com.parkinglot.design.vehicle;

import com.parkinglot.design.ParkingSpot;
import com.parkinglot.design.SpotSize;

public class Vehicle {
    protected String name;
    protected SpotSize[] validSpotSizes;
    protected ParkingSpot vehicleSpot;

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
