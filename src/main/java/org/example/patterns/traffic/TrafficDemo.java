package org.example.patterns.traffic;

import org.example.patterns.traffic.adapter.LegacyTimerAdapter;
import org.example.patterns.traffic.composite.Intersection;
import org.example.patterns.traffic.composite.TrafficLightUnit;
import org.example.patterns.traffic.composite.TrafficUnit;
import org.example.patterns.traffic.factory.TrafficLightFactory;
import org.example.patterns.traffic.timer.Timer;

public class TrafficDemo {
    public static void main(String[] args) {
        Timer timer = new LegacyTimerAdapter();
        TrafficLightFactory factory = new TrafficLightFactory(timer);

        TrafficUnit car = new TrafficLightUnit(factory.createCarLight(true));
        TrafficUnit ped = new TrafficLightUnit(factory.createPedestrianLight(true));
        TrafficUnit train = new TrafficLightUnit(factory.createTrainLight(false));

        Intersection intersection = new Intersection();
        intersection.add(car);
        intersection.add(ped);
        intersection.add(train);

        intersection.cycle();
    }
}


