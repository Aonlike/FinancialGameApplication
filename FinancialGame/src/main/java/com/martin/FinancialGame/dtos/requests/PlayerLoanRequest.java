package com.martin.FinancialGame.dtos.requests;

public class PlayerLoanRequest {
    private final double amount;

    public PlayerLoanRequest(double amount) {
        this.amount = amount;
    }

    public double getAmount() {
        return amount;
    }

    @Override
    public String toString() {
        return "PlayerLoanRequestDto{" +
                "amount=" + amount +
                '}';
    }
}
