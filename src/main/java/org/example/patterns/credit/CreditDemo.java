package org.example.patterns.credit;

import org.example.patterns.credit.model.LoanApplication;

public class CreditDemo {
    public static void main(String[] args) {
        CreditPipeline pipeline = new CreditPipeline();
        LoanApplication ok = new LoanApplication("ID123", 28, 60_000, 200_000);
        LoanApplication risky = new LoanApplication("ID999X", 35, 100_000, 300_000);
        LoanApplication minor = new LoanApplication("UNDER", 16, 40_000, 50_000);

        System.out.println("OK => approvedAmount=" + pipeline.process(ok).approvedAmount);
        System.out.println("RISKY => declineReason=" + pipeline.process(risky).declineReason);
        System.out.println("MINOR => declineReason=" + pipeline.process(minor).declineReason);
    }
}


