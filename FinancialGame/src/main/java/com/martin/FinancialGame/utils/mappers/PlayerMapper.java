package com.martin.FinancialGame.utils.mappers;

import com.martin.FinancialGame.data.models.Player;
import com.martin.FinancialGame.dtos.responses.PlayerResponse;

public class PlayerMapper {
    public static PlayerResponse toResponse(Player player) {
        return new PlayerResponse(
                player.getId(),
                player.getName(),
                player.getCash(),
                player.getLoanBalance(),
                player.getCreditScore(),
                player.getCurrentRound(),
                player.getRentType(),
                player.isMissedNextSalary()
        );
    }
}
