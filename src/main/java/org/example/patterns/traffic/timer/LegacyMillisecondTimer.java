package org.example.patterns.traffic.timer;

public class LegacyMillisecondTimer {
    public void pause(long millis) {
        try { Thread.sleep(millis); } catch (InterruptedException ignored) {}
    }
}


