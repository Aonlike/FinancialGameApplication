package com.martin.FinancialGame.dtos.responses;

public class GameRoundResponse {
    private final String id;
    private final String playerId;
    private final int roundNumber;
    private final String rentType;
    private final double rentCost;
    private final double survivalCost;
    private final double loanPaidThisRound;
    private final int diceRoll;
    private final String eventDescription;
    private final double salaryReceived;
    private final double cashAtStartOfRound;
    private final double cashAtEndOfRound;
    private final double netWorthAtEnd;

    public GameRoundResponse(String id, String playerId, int roundNumber, String rentType, double rentCost, double survivalCost, double loanPaidThisRound, int diceRoll, String eventDescription, double salaryReceived, double cashAtStartOfRound, double cashAtEndOfRound, double netWorthAtEnd) {
        this.id = id;
        this.playerId = playerId;
        this.roundNumber = roundNumber;
        this.rentType = rentType;
        this.rentCost = rentCost;
        this.survivalCost = survivalCost;
        this.loanPaidThisRound = loanPaidThisRound;
        this.diceRoll = diceRoll;
        this.eventDescription = eventDescription;
        this.salaryReceived = salaryReceived;
        this.cashAtStartOfRound = cashAtStartOfRound;
        this.cashAtEndOfRound = cashAtEndOfRound;
        this.netWorthAtEnd = netWorthAtEnd;
    }

    public String getId() {
        return id;
    }

    public String getPlayerId() {
        return playerId;
    }

    public int getRoundNumber() {
        return roundNumber;
    }

    public String getRentType() {
        return rentType;
    }

    public double getRentCost() {
        return rentCost;
    }

    public double getSurvivalCost() {
        return survivalCost;
    }

    public double getLoanPaidThisRound() {
        return loanPaidThisRound;
    }

    public int getDiceRoll() {
        return diceRoll;
    }

    public String getEventDescription() {
        return eventDescription;
    }

    public double getSalaryReceived() {
        return salaryReceived;
    }

    public double getCashAtStartOfRound() {
        return cashAtStartOfRound;
    }

    public double getCashAtEndOfRound() {
        return cashAtEndOfRound;
    }

    public double getNetWorthAtEnd() {
        return netWorthAtEnd;
    }
}
