package org.example.patterns.credit;

import org.example.patterns.credit.chain.DefaultLoanHandlerChain;
import org.example.patterns.credit.chain.LoanHandler;
import org.example.patterns.credit.decorator.LoggingHandlerDecorator;
import org.example.patterns.credit.handlers.AgeHandler;
import org.example.patterns.credit.handlers.FinalDecisionHandler;
import org.example.patterns.credit.handlers.IncomeHandler;
import org.example.patterns.credit.handlers.LimitByScoreHandler;
import org.example.patterns.credit.adapter.FraudHandlerAdapter;
import org.example.patterns.credit.model.LoanApplication;
import org.example.patterns.credit.proxy.CachedCreditBureauProxy;
import org.example.patterns.credit.proxy.CreditBureau;
import org.example.patterns.credit.proxy.RemoteCreditBureau;

import java.util.List;

public class CreditPipeline {
    public LoanApplication process(LoanApplication app) {
        CreditBureau bureau = new CachedCreditBureauProxy(new RemoteCreditBureau());

        List<LoanHandler> chain = List.of(
                new LoggingHandlerDecorator("Age", new AgeHandler()),
                new LoggingHandlerDecorator("Income", new IncomeHandler(30_000)),
                new LoggingHandlerDecorator("Fraud", new FraudHandlerAdapter()),
                new LoggingHandlerDecorator("Limit", new LimitByScoreHandler(bureau)),
                new LoggingHandlerDecorator("Final", new FinalDecisionHandler())
        );

        new DefaultLoanHandlerChain(chain).next(app);
        return app;
    }
}


