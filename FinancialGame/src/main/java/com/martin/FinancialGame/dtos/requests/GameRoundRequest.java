package com.martin.FinancialGame.dtos.requests;

public class GameRoundRequest {
    private final String playerId;
    private final int roundNumber;
    private final String rentType;

    public GameRoundRequest(String playerId, int roundNumber, String rentType) {
        this.playerId = playerId;
        this.roundNumber = roundNumber;
        this.rentType = rentType;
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
    @Override
    public String toString() {
        return "GameRoundRequestDto{" +
                "playerId='" + playerId + '\'' +
                ", roundNumber=" + roundNumber +
                ", rentType='" + rentType + '\'' +
                '}';
    }
}
