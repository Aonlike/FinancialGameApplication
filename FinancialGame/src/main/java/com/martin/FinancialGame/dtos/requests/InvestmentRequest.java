package com.martin.FinancialGame.dtos.requests;

public class InvestmentRequest {
    private String playerId;
    private double investedAmount;
    private double returnAmount;
    private int payoutRound;

    public InvestmentRequest(String playerId, double investedAmount, double returnAmount, int payoutRound) {
        this.playerId = playerId;
        this.investedAmount = investedAmount;
        this.returnAmount = returnAmount;
        this.payoutRound = payoutRound;
    }

    public String getPlayerId() {
        return playerId;
    }

    public double getInvestedAmount() {
        return investedAmount;
    }

    public double getReturnAmount() {
        return returnAmount;
    }

    public int getPayoutRound() {
        return payoutRound;
    }

}

