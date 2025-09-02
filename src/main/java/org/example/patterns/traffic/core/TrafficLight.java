package org.example.patterns.traffic.core;

import org.example.patterns.traffic.LightHardware;
import org.example.patterns.traffic.timer.Timer;

public abstract class TrafficLight {
    protected final LightHardware hardware;
    protected final Timer timer;

    protected TrafficLight(LightHardware hardware, Timer timer) {
        this.hardware = hardware;
        this.timer = timer;
    }

    public abstract void cycle();
}


