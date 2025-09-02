package org.example.patterns.credit.proxy;

public class RemoteCreditBureau implements CreditBureau {
    public int score(String applicantId) {
        System.out.println("Calling remote bureau...");
        return 700;
    }
}


