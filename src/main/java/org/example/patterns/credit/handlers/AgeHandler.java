package org.example.patterns.credit.handlers;

import org.example.patterns.credit.chain.LoanHandler;
import org.example.patterns.credit.chain.LoanHandlerChain;
import org.example.patterns.credit.model.LoanApplication;

public class AgeHandler implements LoanHandler {
    public void handle(LoanApplication app, LoanHandlerChain chain) {
        if (app.age < 18) {
            app.approved = false;
            app.declineReason = "Age < 18";
            return;
        }
        chain.next(app);
    }
}


