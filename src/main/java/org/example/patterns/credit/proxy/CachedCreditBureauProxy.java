package org.example.patterns.credit.proxy;

import java.util.HashMap;
import java.util.Map;

public class CachedCreditBureauProxy implements CreditBureau {
    private final CreditBureau delegate;
    private final Map<String, Integer> cache = new HashMap<>();

    public CachedCreditBureauProxy(CreditBureau delegate) {
        this.delegate = delegate;
    }

    public int score(String applicantId) {
        return cache.computeIfAbsent(applicantId, delegate::score);
    }
}


