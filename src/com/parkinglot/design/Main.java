package com.parkinglot.design;

import com.parkinglot.design.vehicle.Bus;
import com.parkinglot.design.vehicle.Car;
import com.parkinglot.design.vehicle.MotorCycle;

public class Main {
    public static void main(String[] args) {
        // Our lot has 1 spot of each size
        ParkingLot parkingLot = new ParkingLot(1,1,1);
        System.out.println("Parking Lot created with 1 Small, 1 Medium, 1 Large spot.\n");

        // Create some vehicles
        Car car1 = new Car("car1");
        MotorCycle motorCycle1 = new MotorCycle("motorCycle1");
        Bus bus1 = new Bus("bus1");
        Car car2 = new Car("car2"); // This car won't find a spot

        // Park a motorcycle. It should take the SMALL spot.
        parkingLot.parkVehicle(motorCycle1);

        // Park a car. It should take the MEDIUM spot.
        parkingLot.parkVehicle(car1);

        // Park a bus. It should take the LARGE spot.
        parkingLot.parkVehicle(bus1);
        System.out.println("\n--- All spots are now taken ---\n");

        // Try to park another car. It should fail.
        parkingLot.parkVehicle(car2);

        System.out.println("\n--- Un-parking car1 to free up a MEDIUM spot ---\n");
        parkingLot.unParkVehicle(car1);

        // Now, parking car2 should succeed.
        parkingLot.parkVehicle(car2);
    }
}
