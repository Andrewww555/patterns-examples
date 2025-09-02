package org.example.patterns.traffic.composite;

import java.util.ArrayList;
import java.util.List;

public class Intersection implements TrafficUnit {
    private final List<TrafficUnit> units = new ArrayList<>();
    public void add(TrafficUnit unit) { units.add(unit); }
    public void cycle() { for (TrafficUnit u : units) u.cycle(); }
}


