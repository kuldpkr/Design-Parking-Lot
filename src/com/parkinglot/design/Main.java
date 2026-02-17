package com.parkinglot.design;

import com.parkinglot.design.vehicle.Bus;
import com.parkinglot.design.vehicle.Car;
import com.parkinglot.design.vehicle.MotorCycle;

public class Main {
    public static void main(String[] args) {
        ParkingLot parkingLot = new ParkingLot(1,1,1);

        // create some vehicles of different type
        Car car1 = new Car("car1");
        MotorCycle motorCycle1 = new MotorCycle("motorCycle1");
        Bus bus1 = new Bus("bus1");

        Car car2 = new Car("car2");
        MotorCycle motorCycle2 = new MotorCycle("motorCycle2");
        Bus bus2 = new Bus("bus2");

        parkingLot.parkVehicle(car1);
        parkingLot.parkVehicle(motorCycle1);

        parkingLot.unParkVehicle(car1);
        parkingLot.unParkVehicle(car2);

        parkingLot.parkVehicle(motorCycle1);

        parkingLot.parkVehicle(bus1);
        parkingLot.parkVehicle(bus2);

    }
}
