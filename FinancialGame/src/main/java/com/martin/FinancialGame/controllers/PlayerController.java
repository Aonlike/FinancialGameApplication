package com.martin.FinancialGame.controllers;

import com.martin.FinancialGame.dtos.responses.PlayerResponse;
import com.martin.FinancialGame.services.PlayerService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/players")
@CrossOrigin(origins = "http://localhost:5173")
@RequiredArgsConstructor
public class PlayerController {
    private final PlayerService playerService;

    @GetMapping("/{id}")
    public PlayerResponse getPlayer(@PathVariable String id) {
        return playerService.getPlayer(id);
    }
}
