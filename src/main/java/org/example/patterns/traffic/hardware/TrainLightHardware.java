package org.example.patterns.traffic.hardware;

import org.example.patterns.traffic.LightHardware;

public class TrainLightHardware implements LightHardware {
    public void redOn()    { System.out.println("[TRAIN] BARRIER DOWN + RED"); }
    public void yellowOn() { System.out.println("[TRAIN] PREPARE"); }
    public void greenOn()  { System.out.println("[TRAIN] CLEAR"); }
    public void allOff()   { System.out.println("[TRAIN] OFF"); }
}


