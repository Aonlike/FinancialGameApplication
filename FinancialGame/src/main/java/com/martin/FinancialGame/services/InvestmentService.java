package com.martin.FinancialGame.services;

import com.martin.FinancialGame.data.models.Investment;
import com.martin.FinancialGame.data.repositories.InvestmentRepository;
import com.martin.FinancialGame.dtos.responses.InvestmentResponse;
import com.martin.FinancialGame.utils.mappers.InvestmentMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class InvestmentService {

    private final InvestmentRepository investmentRepository;

    public Investment saveInvestment(Investment investment) {
        return investmentRepository.save(investment);
    }

    public List<Investment> findInvestmentsToPay(String playerId, int payoutRound) {
        return investmentRepository.findByPlayerIdAndPayoutRoundAndIsPaidFalse(
                playerId,
                payoutRound
        );
    }

    public List<InvestmentResponse> getAllInvestments(String playerId) {
        return investmentRepository.findByPlayerId(playerId).stream()
                .map(InvestmentMapper::toResponse)
                .toList();

    }
}