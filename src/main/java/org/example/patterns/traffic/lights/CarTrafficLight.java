package org.example.patterns.traffic.lights;

import org.example.patterns.traffic.LightHardware;
import org.example.patterns.traffic.core.TrafficLight;
import org.example.patterns.traffic.timer.Timer;

public class CarTrafficLight extends TrafficLight {
    public CarTrafficLight(LightHardware hardware, Timer timer) { super(hardware, timer); }
    public void cycle() {
        hardware.allOff();
        hardware.redOn();    timer.sleepSeconds(5);
        hardware.allOff();
        hardware.greenOn();  timer.sleepSeconds(5);
        hardware.allOff();
        hardware.yellowOn(); timer.sleepSeconds(2);
    }
}


