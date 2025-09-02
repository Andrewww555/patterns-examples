package org.example.patterns.traffic.lights;

import org.example.patterns.traffic.LightHardware;
import org.example.patterns.traffic.core.TrafficLight;
import org.example.patterns.traffic.timer.Timer;

public class TrainTrafficLight extends TrafficLight {
    public TrainTrafficLight(LightHardware hardware, Timer timer) { super(hardware, timer); }
    public void cycle() {
        hardware.allOff();
        hardware.redOn();    timer.sleepSeconds(15);
        hardware.allOff();
        hardware.greenOn();  timer.sleepSeconds(5);
    }
}


