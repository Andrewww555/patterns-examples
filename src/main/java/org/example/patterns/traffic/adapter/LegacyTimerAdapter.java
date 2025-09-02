package org.example.patterns.traffic.adapter;

import org.example.patterns.traffic.timer.LegacyMillisecondTimer;
import org.example.patterns.traffic.timer.Timer;

public class LegacyTimerAdapter implements Timer {
    private final LegacyMillisecondTimer legacy = new LegacyMillisecondTimer();
    public void sleepSeconds(int seconds) { legacy.pause(seconds * 10L); }
}


