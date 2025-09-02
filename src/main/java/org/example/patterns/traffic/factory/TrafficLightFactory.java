package org.example.patterns.traffic.factory;

import org.example.patterns.traffic.LightHardware;
import org.example.patterns.traffic.decorator.LoggingHardwareDecorator;
import org.example.patterns.traffic.hardware.CarLightHardware;
import org.example.patterns.traffic.hardware.PedestrianLightHardware;
import org.example.patterns.traffic.hardware.TrainLightHardware;
import org.example.patterns.traffic.core.TrafficLight;
import org.example.patterns.traffic.lights.CarTrafficLight;
import org.example.patterns.traffic.lights.PedestrianTrafficLight;
import org.example.patterns.traffic.lights.TrainTrafficLight;
import org.example.patterns.traffic.timer.Timer;

public class TrafficLightFactory {
    private final Timer timer;
    public TrafficLightFactory(Timer timer) { this.timer = timer; }

    public TrafficLight createCarLight(boolean withLogging) {
        LightHardware hw = new CarLightHardware();
        if (withLogging) hw = new LoggingHardwareDecorator(hw);
        return new CarTrafficLight(hw, timer);
    }

    public TrafficLight createPedestrianLight(boolean withLogging) {
        LightHardware hw = new PedestrianLightHardware();
        if (withLogging) hw = new LoggingHardwareDecorator(hw);
        return new PedestrianTrafficLight(hw, timer);
    }

    public TrafficLight createTrainLight(boolean withLogging) {
        LightHardware hw = new TrainLightHardware();
        if (withLogging) hw = new LoggingHardwareDecorator(hw);
        return new TrainTrafficLight(hw, timer);
    }
}


