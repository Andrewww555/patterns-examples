package org.example.patterns.traffic.hardware;

import org.example.patterns.traffic.LightHardware;

public class CarLightHardware implements LightHardware {
    public void redOn()    { System.out.println("[CAR] RED"); }
    public void yellowOn() { System.out.println("[CAR] YELLOW"); }
    public void greenOn()  { System.out.println("[CAR] GREEN"); }
    public void allOff()   { System.out.println("[CAR] OFF"); }
}


