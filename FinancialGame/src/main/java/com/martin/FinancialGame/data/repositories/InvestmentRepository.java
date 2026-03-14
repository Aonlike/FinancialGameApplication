package com.martin.FinancialGame.data.repositories;

import com.martin.FinancialGame.data.models.Investment;
import org.springframework.data.mongodb.repository.MongoRepository;
import java.util.List;

public interface InvestmentRepository extends MongoRepository<Investment, String> {
    List<Investment> findByPlayerIdAndPayoutRoundAndIsPaidFalse(
            String playerId,
            int payoutRound
    );

    List<Investment> findByPlayerId(String playerId);
}