package org.example.patterns.credit.chain;

import org.example.patterns.credit.model.LoanApplication;

public interface LoanHandler {
    void handle(LoanApplication app, LoanHandlerChain chain);
}


