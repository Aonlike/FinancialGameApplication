package com.martin.FinancialGame.data.repositories;

import com.martin.FinancialGame.data.models.GameRound;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;
import java.util.Optional;

public interface GameRoundRepository extends MongoRepository<GameRound, String> {
    List<GameRound> findByPlayerIdOrderByRoundNumber(String playerId);
    Optional<GameRound> findByPlayerIdAndRoundNumber(String playerId, int roundNumber);

    List<GameRound> findByPlayerIdOrderByRoundNumberAsc(String playerId);
}
