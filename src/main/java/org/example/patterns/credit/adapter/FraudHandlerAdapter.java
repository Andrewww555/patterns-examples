package org.example.patterns.credit.adapter;

import org.example.patterns.credit.chain.LoanHandler;
import org.example.patterns.credit.chain.LoanHandlerChain;
import org.example.patterns.credit.model.LoanApplication;

public class FraudHandlerAdapter implements LoanHandler {
    private final ExternalFraudService external = new ExternalFraudService();

    public void handle(LoanApplication app, LoanHandlerChain chain) {
        if (external.isSuspicious(app.applicantId, app.requestedAmount)) {
            app.approved = false;
            app.declineReason = "Fraud suspicion";
            return;
        }
        chain.next(app);
    }
}


