package org.example.patterns.credit.handlers;

import org.example.patterns.credit.chain.LoanHandler;
import org.example.patterns.credit.chain.LoanHandlerChain;
import org.example.patterns.credit.model.LoanApplication;

public class IncomeHandler implements LoanHandler {
    private final int minIncome;
    public IncomeHandler(int minIncome) { this.minIncome = minIncome; }

    public void handle(LoanApplication app, LoanHandlerChain chain) {
        if (app.monthlyIncome < minIncome) {
            app.approved = false;
            app.declineReason = "Low income";
            return;
        }
        chain.next(app);
    }
}


