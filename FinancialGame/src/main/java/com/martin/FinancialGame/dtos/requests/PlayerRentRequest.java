package com.martin.FinancialGame.dtos.requests;

public class PlayerRentRequest {
    private final String rentType;

    public PlayerRentRequest(String rentType) {
        this.rentType = rentType;
    }

    public String getRentType() {
        return rentType;
    }

    @Override
    public String toString() {
        return "PlayerRentRequestDto{" +
                "rentType='" + rentType + '\'' +
                '}';
    }
}
