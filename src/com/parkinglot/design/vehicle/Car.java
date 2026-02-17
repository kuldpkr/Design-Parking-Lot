package com.parkinglot.design.vehicle;

import com.parkinglot.design.SpotSize;

public class Car extends Vehicle{
    public Car(String name) {
        super();
        this.name = name;
        validSpotSizes = new SpotSize[]{SpotSize.MEDIUM, SpotSize.LARGE};
    }
}
