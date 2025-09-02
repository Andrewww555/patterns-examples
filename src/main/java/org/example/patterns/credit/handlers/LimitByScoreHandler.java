package org.example.patterns.credit.handlers;

import org.example.patterns.credit.chain.LoanHandler;
import org.example.patterns.credit.chain.LoanHandlerChain;
import org.example.patterns.credit.model.LoanApplication;
import org.example.patterns.credit.proxy.CreditBureau;

public class LimitByScoreHandler implements LoanHandler {
    private final CreditBureau bureau;
    public LimitByScoreHandler(CreditBureau bureau) { this.bureau = bureau; }

    public void handle(LoanApplication app, LoanHandlerChain chain) {
        int score = bureau.score(app.applicantId);
        int max = score >= 750 ? 300_000 : score >= 650 ? 150_000 : 50_000;
        if (app.requestedAmount > max) { app.approved = true; app.approvedAmount = max; return; }
        chain.next(app);
    }
}


