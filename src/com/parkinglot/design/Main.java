package com.parkinglot.design;

import com.parkinglot.design.vehicle.Bus;
import com.parkinglot.design.vehicle.Car;
import com.parkinglot.design.vehicle.MotorCycle;
import com.parkinglot.design.vehicle.Vehicle;

public class Main {
    public static void main(String[] args) {
        // Our lot has 1 spot of each size
        ParkingLot parkingLot = new ParkingLot(1,1,1);
        System.out.println("Parking Lot created with 1 Small, 1 Medium, 1 Large spot.\n");

        // Create some vehicles
        Vehicle car1 = new Car("car1");
        Vehicle motorCycle1 = new MotorCycle("motorCycle1");
        Vehicle bus1 = new Bus("bus1");
        Vehicle bus2 = new Bus("bus2");
        Vehicle car2 = new Car("car2"); // This car won't find a spot

        // Park a motorcycle. It should take the SMALL spot.
        parkAndReport(parkingLot, motorCycle1);

        // Park a car. It should take the MEDIUM spot.
        parkAndReport(parkingLot, car1);

        // Park a bus. It should take the LARGE spot.
        parkAndReport(parkingLot, bus1);
        System.out.println("\n--- All spots are now taken ---\n");

        // Try to park another car. It should fail.
        parkAndReport(parkingLot, car2);

        System.out.println("\n--- Un-parking car1 to free up a MEDIUM spot ---\n");
        unparkAndReport(parkingLot, car1);

        // Now, parking car2 should succeed.
        parkAndReport(parkingLot, car2);

        // Now, parking bus2. No Large space available to park it
        parkAndReport(parkingLot, bus2);
    }

    private static void parkAndReport(ParkingLot lot, Vehicle vehicle) {
        ParkingSpot spot = lot.parkVehicle(vehicle);
        if (spot != null) {
            System.out.println("Vehicle " + vehicle.getName() + " parked in spot " + spot.getSpotNumber() + " (" + spot.getSpotSize() + ").");
        } else {
            System.out.println("No free spot available to park vehicle " + vehicle.getName());
        }
    }

    private static void unparkAndReport(ParkingLot lot, Vehicle vehicle) {
        if (lot.unParkVehicle(vehicle)) {
            System.out.println("Vehicle " + vehicle.getName() + " was successfully un-parked.");
        } else {
            System.out.println("Vehicle " + vehicle.getName() + " is not parked in this Parking Lot.");
        }
    }
}
