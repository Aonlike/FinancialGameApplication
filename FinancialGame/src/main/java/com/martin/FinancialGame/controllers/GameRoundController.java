package com.martin.FinancialGame.controllers;

import com.martin.FinancialGame.dtos.responses.GameRoundResponse;
import com.martin.FinancialGame.services.GameRoundService;
import com.martin.FinancialGame.utils.mappers.GameRoundMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/rounds")
@CrossOrigin(origins = "http://localhost:5173")

public class GameRoundController {
    private final GameRoundService gameRoundService;

    @GetMapping("/player/{playerId}")
    public List<GameRoundResponse> getRounds(@PathVariable String playerId) {
        return gameRoundService.getAllRounds(playerId).stream().map(GameRoundMapper::toResponse).toList();
    }
}
