package org.example.patterns.traffic.hardware;

import org.example.patterns.traffic.LightHardware;

public class PedestrianLightHardware implements LightHardware {
    public void redOn()    { System.out.println("[PED] STOP"); }
    public void yellowOn() { System.out.println("[PED] WAIT"); }
    public void greenOn()  { System.out.println("[PED] WALK"); }
    public void allOff()   { System.out.println("[PED] OFF"); }
}


