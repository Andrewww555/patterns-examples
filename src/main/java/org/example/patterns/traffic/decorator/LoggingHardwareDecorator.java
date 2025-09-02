package org.example.patterns.traffic.decorator;

import org.example.patterns.traffic.LightHardware;

public class LoggingHardwareDecorator implements LightHardware {
    private final LightHardware delegate;
    public LoggingHardwareDecorator(LightHardware delegate) { this.delegate = delegate; }
    public void redOn()    { System.out.println("LOG: redOn");    delegate.redOn(); }
    public void yellowOn() { System.out.println("LOG: yellowOn"); delegate.yellowOn(); }
    public void greenOn()  { System.out.println("LOG: greenOn");  delegate.greenOn(); }
    public void allOff()   { System.out.println("LOG: allOff");   delegate.allOff(); }
}


