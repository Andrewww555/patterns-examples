package org.example.patterns.credit.chain;

import org.example.patterns.credit.model.LoanApplication;

import java.util.List;

public class DefaultLoanHandlerChain implements LoanHandlerChain {
    private final List<LoanHandler> handlers;
    private int index = 0;

    public DefaultLoanHandlerChain(List<LoanHandler> handlers) {
        this.handlers = handlers;
    }

    public void next(LoanApplication app) {
        if (index < handlers.size()) {
            LoanHandler current = handlers.get(index++);
            current.handle(app, this);
        }
    }
}


