package org.example.patterns.traffic.composite;

import org.example.patterns.traffic.core.TrafficLight;

public class TrafficLightUnit implements TrafficUnit {
    private final TrafficLight light;
    public TrafficLightUnit(TrafficLight light) { this.light = light; }
    public void cycle() { light.cycle(); }
}


