package org.example.patterns.credit.adapter;

public class ExternalFraudService {
    public boolean isSuspicious(String personId, int amount) {
        return personId.endsWith("X") && amount > 100000;
    }
}


