package com.parkinglot.design.vehicle;

import com.parkinglot.design.SpotSize;

public class Bus extends Vehicle {
    public Bus(String name) {
        super();
        this.name = name;
        validSpotSizes = new SpotSize[]{SpotSize.LARGE};
    }
}
