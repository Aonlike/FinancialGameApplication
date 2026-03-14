package com.martin.FinancialGame.controllers;

import com.martin.FinancialGame.dtos.requests.PlayerLoanRequest;
import com.martin.FinancialGame.dtos.requests.PlayerRentRequest;
import com.martin.FinancialGame.dtos.requests.PlayerRequest;
import com.martin.FinancialGame.dtos.responses.GameRoundResponse;
import com.martin.FinancialGame.dtos.responses.PlayerResponse;
import com.martin.FinancialGame.dtos.responses.RollResponse;
import com.martin.FinancialGame.services.GameRoundService;
import com.martin.FinancialGame.services.GameService;
import com.martin.FinancialGame.utils.mappers.GameRoundMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/games")
@RequiredArgsConstructor
@CrossOrigin(origins="http://localhost:5173")
public class GameController {
    private final GameService gameService;
    private final GameRoundService gameRoundService;

    @PostMapping
    public PlayerResponse start(@RequestBody PlayerRequest request) {
        return gameService.startGame(request.name());
    }

    @PostMapping("/{playerId}/rent")
    public PlayerResponse rent(@PathVariable String playerId,@RequestBody PlayerRentRequest dto){
        return gameService.chooseRent(playerId, dto.getRentType());
    }

    @PostMapping("/{playerId}/loan")
    public PlayerResponse loan(@PathVariable String playerId, @RequestBody PlayerLoanRequest dto) {
        return gameService.payLoan(playerId, dto.getAmount());
    }

    @PostMapping("/{playerId}/roll")
    public RollResponse roll(@PathVariable String playerId) {
        return gameService.rollDice(playerId);
    }

    @PostMapping("/{playerId}/advance")
    public PlayerResponse advance(@PathVariable String playerId) {
        return gameService.advanceRound(playerId);
    }

    @GetMapping("/{playerId}/rounds")
    public List<GameRoundResponse> getRounds(@PathVariable String playerId) {
        return gameRoundService.getAllRounds(playerId).stream()
                .map(GameRoundMapper::toResponse).toList();
    }
}


