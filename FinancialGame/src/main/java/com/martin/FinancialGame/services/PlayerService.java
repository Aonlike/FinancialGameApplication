package com.martin.FinancialGame.services;

import com.martin.FinancialGame.data.models.Player;
import com.martin.FinancialGame.data.repositories.PlayerRepository;
import com.martin.FinancialGame.dtos.responses.PlayerResponse;
import com.martin.FinancialGame.utils.mappers.PlayerMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class PlayerService {
    private final PlayerRepository playerRepository;

    public PlayerResponse createNewPlayer(String name) {
        Player player = new Player();
        player.setId(UUID.randomUUID().toString());
        player.setName(name);
        player.setCurrentRound(1);
        player.setCash(0.0);
        player.setLoanBalance(0.0);
        player.setMissedNextSalary(false);
        return PlayerMapper.toResponse(playerRepository.save(player));
    }

    public PlayerResponse getPlayer(String id) {
        Player player = playerRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Player not found"));
        return PlayerMapper.toResponse(player);
    }

    public Player getPlayerEntity(String id) {
        return playerRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Player not found"));
    }
    public Player savePlayer(Player player) {
        return playerRepository.save(player);
    }

}
