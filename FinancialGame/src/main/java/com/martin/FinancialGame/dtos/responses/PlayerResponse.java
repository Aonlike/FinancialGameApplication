package com.martin.FinancialGame.dtos.responses;

public class PlayerResponse {
        private final String id;
        private final String name;
        private final double cash;
        private final double loanBalance;
        private final int creditScore;
        private final int currentRound;
        private final String rentType;
        private final boolean missedNextSalary;

    public PlayerResponse(String id, String name, double cash, double loanBalance, int creditScore, int currentRound,
            String rentType,
            boolean missedNextSalary) {

        this.id = id;
        this.name = name;
        this.cash = cash;
        this.loanBalance = loanBalance;
        this.creditScore = creditScore;
        this.currentRound = currentRound;
        this.rentType = rentType;
        this.missedNextSalary = missedNextSalary;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getCash() {
        return cash;
    }

    public double getLoanBalance() {
        return loanBalance;
    }

    public int getCreditScore() {
        return creditScore;
    }

    public int getCurrentRound() {
        return currentRound;
    }

    public String getRentType() {
        return rentType;
    }

    public boolean isMissedNextSalary() {
        return missedNextSalary;
    }
}
