package com.martin.FinancialGame.services;

import com.martin.FinancialGame.data.models.GameRound;
import com.martin.FinancialGame.data.repositories.GameRoundRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class GameRoundService {
    private final GameRoundRepository repository;

    public GameRound save(GameRound gameRound) {
        return repository.save(gameRound);
    }

    public Optional<GameRound> findCurrent(String playerId, int round) {
        return repository.findByPlayerIdAndRoundNumber(playerId, round);
    }

    public List<GameRound> getAllRounds(String playerId) {
        return repository.findByPlayerIdOrderByRoundNumber(playerId);
    }

}
