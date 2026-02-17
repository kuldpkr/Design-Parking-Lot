package com.parkinglot.design.vehicle;

import com.parkinglot.design.SpotSize;

public class MotorCycle extends Vehicle{
    public MotorCycle(String name) {
        super(name, new SpotSize[]{SpotSize.SMALL, SpotSize.MEDIUM, SpotSize.LARGE});
    }
}
