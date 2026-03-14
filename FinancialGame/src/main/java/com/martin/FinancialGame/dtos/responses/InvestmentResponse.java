package com.martin.FinancialGame.dtos.responses;

public class InvestmentResponse {

    private String id;
    private String playerId;
    private double investedAmount;
    private double returnAmount;
    private int payoutRound;
    private boolean isPaid;

    public InvestmentResponse(String id,String playerId,double investedAmount, double returnAmount, int payoutRound, boolean isPaid) {
        this.id = id;
        this.playerId = playerId;
        this.investedAmount = investedAmount;
        this.returnAmount = returnAmount;
        this.payoutRound = payoutRound;
        this.isPaid = isPaid;
    }
    public String getId() {
        return id;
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
        return payoutRound;}

    public boolean isPaid() {
        return isPaid;}
}
