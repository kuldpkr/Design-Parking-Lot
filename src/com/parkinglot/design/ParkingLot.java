package com.parkinglot.design;

import com.parkinglot.design.vehicle.Vehicle;

public class ParkingLot {
    private final ParkingSpot[] parkingSpots;

    public ParkingLot(int smallSpots, int mediumSpots, int largeSpots) {
        int totalSpots = smallSpots + mediumSpots + largeSpots;
        parkingSpots = new ParkingSpot[totalSpots];
        for (int i = 0; i < smallSpots; i++) {
            parkingSpots[i] = new ParkingSpot(i, SpotSize.SMALL);
        }
        for (int i = smallSpots; i < smallSpots + mediumSpots; i++) {
            parkingSpots[i] = new ParkingSpot(i, SpotSize.MEDIUM);
        }
        for (int i = smallSpots + mediumSpots; i < smallSpots + mediumSpots + largeSpots; i++) {
            parkingSpots[i] = new ParkingSpot(i, SpotSize.LARGE);
        }
    }

    public boolean parkVehicle(Vehicle vehicle) {
        SpotSize[] requiredSpotSizes = vehicle.getValidSpotSizes();
        for (ParkingSpot spot : parkingSpots) {
            if(spot.isAvailable()){
                for (SpotSize requiredSpotSize : requiredSpotSizes) {
                    if (spot.getSpotSize() == requiredSpotSize) {
                        spot.occupy();
                        vehicle.setVehicleSpot(spot);
                        System.out.println(spot.getSpotNumber() + " is occupied." + " with " + vehicle.getName());
                        return true;
                    }
                    }
            }
        }
        System.out.println("No free spot available to park vehicle " + vehicle.getName());
        return false;
    }

    public boolean unParkVehicle(Vehicle vehicle){
        ParkingSpot vehicleSpot = vehicle.getVehicleSpot();
        if(vehicleSpot != null){
            vehicleSpot.vacate();
            vehicle.setVehicleSpot(null);
            System.out.println(vehicleSpot.getSpotNumber() + " is vacated." + " with " + vehicle.getName());
            return true;
        } else {
            System.out.println(vehicle.getName() + " is not parked.");
            return false;
        }
    }
}
