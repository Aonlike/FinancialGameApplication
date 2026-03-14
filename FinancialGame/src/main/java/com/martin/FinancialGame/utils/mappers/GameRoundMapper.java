package com.martin.FinancialGame.utils.mappers;

import com.martin.FinancialGame.data.models.GameRound;
import com.martin.FinancialGame.dtos.responses.GameRoundResponse;

public class GameRoundMapper {
    public static GameRoundResponse toResponse(GameRound gameRound){
        return new GameRoundResponse(
                gameRound.getId(),
        gameRound.getPlayerId(),
        gameRound.getRoundNumber(),
        gameRound.getRentType(),
        gameRound.getRentCost(),
        gameRound.getSurvivalCost(),
        gameRound.getLoanPaidThisRound(),
        gameRound.getDiceRoll(),
        gameRound.getEventDescription(),
        gameRound.getSalaryReceived(),
        gameRound.getCashAtStartOfRound(),
        gameRound.getCashAtEndOfRound(),
        gameRound.getNetWorthAtEnd()
        ) ;
    }

}
