package org.example.patterns.traffic.timer;

public class SystemTimer implements Timer {
    public void sleepSeconds(int seconds) {
        try { Thread.sleep(seconds * 10L); } catch (InterruptedException ignored) {}
    }
}


