package org.example.patterns.credit.chain;

import org.example.patterns.credit.model.LoanApplication;

public interface LoanHandlerChain {
    void next(LoanApplication app);
}


