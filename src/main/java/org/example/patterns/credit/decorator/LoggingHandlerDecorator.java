package org.example.patterns.credit.decorator;

import org.example.patterns.credit.chain.LoanHandler;
import org.example.patterns.credit.chain.LoanHandlerChain;
import org.example.patterns.credit.model.LoanApplication;

public class LoggingHandlerDecorator implements LoanHandler {
    private final LoanHandler delegate; private final String name;
    public LoggingHandlerDecorator(String name, LoanHandler delegate) { this.name = name; this.delegate = delegate; }
    public void handle(LoanApplication app, LoanHandlerChain chain) {
        System.out.println("Entering " + name + " for " + app.applicantId);
        delegate.handle(app, chain);
        System.out.println("Leaving " + name + " approved=" + app.approved + " reason=" + app.declineReason);
    }
}


