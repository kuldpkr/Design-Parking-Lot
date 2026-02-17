package com.parkinglot.design;

import com.parkinglot.design.vehicle.Vehicle;

import java.util.ArrayList;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;

public class ParkingLot {
    private final Map<SpotSize, List<ParkingSpot>> spots;
    private int spotCounter = 0;

    public ParkingLot(int smallSpots, int mediumSpots, int largeSpots) {
        spots = new EnumMap<>(SpotSize.class);
        spots.put(SpotSize.SMALL, createSpots(smallSpots, SpotSize.SMALL));
        spots.put(SpotSize.MEDIUM, createSpots(mediumSpots, SpotSize.MEDIUM));
        spots.put(SpotSize.LARGE, createSpots(largeSpots, SpotSize.LARGE));
    }

    private List<ParkingSpot> createSpots(int count, SpotSize size) {
        List<ParkingSpot> spotList = new ArrayList<>();
        for (int i = 0; i < count; i++) {
            spotList.add(new ParkingSpot(spotCounter++, size));
        }
        return spotList;
    }

    public boolean parkVehicle(Vehicle vehicle) {
        // Iterate through the valid spot sizes for the vehicle (e.g., for Car: MEDIUM, then LARGE)
        SpotSize[] requiredSpotSizes = vehicle.getValidSpotSizes();
        for (SpotSize requiredSize : requiredSpotSizes) {
            List<ParkingSpot> availableSpots = spots.get(requiredSize);
            for (ParkingSpot spot : availableSpots) {
                if (spot.isAvailable()) {
                    spot.occupy();
                    vehicle.setVehicleSpot(spot);
                    System.out.println("Vehicle " + vehicle.getName() + " parked in spot " + spot.getSpotNumber() + " (" + spot.getSpotSize() + ").");
                    return true;
                }
            }
        }

        System.out.println("No free spot available to park vehicle " + vehicle.getName());
        return false;
    }

    public boolean unParkVehicle(Vehicle vehicle){
        ParkingSpot vehicleSpot = vehicle.getVehicleSpot();
        if (vehicleSpot != null) {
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
