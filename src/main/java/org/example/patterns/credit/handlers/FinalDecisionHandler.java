package org.example.patterns.credit.handlers;

import org.example.patterns.credit.chain.LoanHandler;
import org.example.patterns.credit.chain.LoanHandlerChain;
import org.example.patterns.credit.model.LoanApplication;

public class FinalDecisionHandler implements LoanHandler {
    public void handle(LoanApplication app, LoanHandlerChain chain) {
        app.approved = true;
        app.approvedAmount = app.requestedAmount;
    }
}


