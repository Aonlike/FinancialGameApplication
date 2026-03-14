package com.martin.FinancialGame.utils.mappers;

import com.martin.FinancialGame.data.models.Investment;
import com.martin.FinancialGame.dtos.responses.InvestmentResponse;

public class InvestmentMapper {
    public static InvestmentResponse toResponse (Investment investment) {
        if (investment == null) {
            return null;
        }
        return new InvestmentResponse(
                investment.getId(),
                investment.getPlayerId(),
                investment.getInvestedAmount(),
                investment.getReturnAmount(),
                investment.getPayoutRound(),
                investment.isPaid()
        );
    }
}
