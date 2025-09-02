package org.example.patterns.credit.model;

public class LoanApplication {
    public final String applicantId;
    public final int age;
    public final int monthlyIncome;
    public final int requestedAmount;
    public boolean approved;
    public int approvedAmount;
    public String declineReason;

    public LoanApplication(String applicantId, int age, int monthlyIncome, int requestedAmount) {
        this.applicantId = applicantId;
        this.age = age;
        this.monthlyIncome = monthlyIncome;
        this.requestedAmount = requestedAmount;
    }
}


