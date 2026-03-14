package com.martin.FinancialGame.services;

import com.martin.FinancialGame.data.models.GameRound;
import com.martin.FinancialGame.data.models.Investment;
import com.martin.FinancialGame.data.models.Player;
import com.martin.FinancialGame.data.repositories.GameRoundRepository;
import com.martin.FinancialGame.data.repositories.InvestmentRepository;
import com.martin.FinancialGame.dtos.responses.PlayerResponse;
import com.martin.FinancialGame.dtos.responses.RollResponse;  // ← NEW IMPORT (added here)
import com.martin.FinancialGame.utils.mappers.PlayerMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Random;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class GameService {
    private final PlayerService playerService;
    private final GameRoundService gameRoundService;
    private final InvestmentRepository investmentRepository;
    private final GameRoundRepository gameRoundRepository;
    private final Random random = new Random();

    public PlayerResponse startGame(String name){
        return playerService.createNewPlayer(name);
    }

    public PlayerResponse chooseRent(String playerId, String rentType) {
        Player player = playerService.getPlayerEntity(playerId);
        double rentCost = calculateRent(player.getCurrentRound(), rentType);

        double oldCash = player.getCash();
        player.setCash(oldCash - rentCost - 700000);
        player.setRentType(rentType);
        playerService.savePlayer(player);

        GameRound round = new GameRound();
        round.setId(UUID.randomUUID().toString());
        round.setPlayerId(playerId);
        round.setRoundNumber(player.getCurrentRound());
        round.setRentCost(rentCost);
        round.setRentType(rentType);
        round.setSurvivalCost(700000);
        round.setCashAtStartOfRound(oldCash);
        round.setCashAtEndOfRound(player.getCash());
        round.setNetWorthAtEnd(player.getCash() - player.getLoanBalance());
        gameRoundService.save(round);

        return PlayerMapper.toResponse(player);
    }

    private double calculateRent(int round, String rentType) {
        return switch (rentType.toUpperCase()){
            case "PARENT" -> 150000 * Math.pow(1.02, round-1);
            case "SHARED" -> 300000;
            case "SINGLE" -> 900000;
            case "LUXURY" -> 1500000;  // ← fixed typo (was 150000)
            default -> 150000;
        };
    }

    public PlayerResponse payLoan(String playerId, double amount) {
        Player player = playerService.getPlayerEntity(playerId);
        if(amount > player.getCash()) throw new RuntimeException("Insufficient funds");
        player.setCash(player.getCash() - amount);
        player.setLoanBalance(Math.max(0, player.getLoanBalance() - amount));

        gameRoundRepository.findByPlayerIdAndRoundNumber(playerId, player.getCurrentRound())
                .ifPresent(round -> {
                    round.setLoanPaidThisRound(round.getLoanPaidThisRound() + amount);
                    gameRoundRepository.save(round);
                });
        playerService.savePlayer(player);
        return PlayerMapper.toResponse(player);
    }

    public RollResponse rollDice(String playerId) {
        Player player = playerService.getPlayerEntity(playerId);
        int roll = random.nextInt(6) + 1;
        String event = switch (roll) {
            case 1 -> { player.setMissedNextSalary(true); yield "Job loss – miss next salary"; }
            case 2 -> { player.setCash(player.getCash() - 400000); yield "Medical emergency – ₦400k"; }
            case 3 -> { player.setCash(player.getCash() - 300000); yield "Family emergency – ₦300k"; }
            case 4 -> { player.setCash(player.getCash() + 200000); yield "Family support +₦200k"; }
            case 5 -> createInvestment(player, 500000, 900000, player.getCurrentRound() + 1);
            case 6 -> {
                int remaining = 4 - player.getCurrentRound();
                for (int i = 1; i <= remaining; i++) {
                    createInvestment(player, 600000, 340000, player.getCurrentRound() + i);
                }
                yield "Big investment – ₦340k each remaining round";
            }
            default -> "Error";
        };

        gameRoundRepository.findByPlayerIdAndRoundNumber(playerId, player.getCurrentRound())
                .ifPresent(round -> {
                    round.setDiceRoll(roll);
                    round.setEventDescription(event);
                    round.setCashAtEndOfRound(player.getCash());
                    round.setNetWorthAtEnd(player.getCash() - player.getLoanBalance());
                    gameRoundRepository.save(round);
                });

        playerService.savePlayer(player);

        // NEW: Create and return RollResponse instead of just PlayerResponse
        PlayerResponse playerResponse = PlayerMapper.toResponse(player);
        return new RollResponse(
                playerResponse,
                roll,                    // the dice number (1-6)
                event                    // the full event description string
        );
    }

    private String createInvestment(Player player, double invest, double ret, int payoutRound) {
        if (player.getCash() < invest) return "Not enough cash for investment";
        player.setCash(player.getCash() - invest);

        Investment investment = new Investment();
        investment.setId(UUID.randomUUID().toString());
        investment.setPlayerId(player.getId());
        investment.setInvestedAmount(invest);
        investment.setReturnAmount(ret);
        investment.setPayoutRound(payoutRound);
        investmentRepository.save(investment);

        return "Investment made – will pay ₦" + ret + " in round " + payoutRound;
    }

    public PlayerResponse advanceRound(String playerId) {
        Player player = playerService.getPlayerEntity(playerId);
        if (player.getCurrentRound() >= 4) throw new RuntimeException("Game Over");

        List<Investment> payouts = investmentRepository
                .findByPlayerIdAndPayoutRoundAndIsPaidFalse(playerId, player.getCurrentRound());
        for (Investment investment : payouts) {
            player.setCash(player.getCash() + investment.getReturnAmount());
            investment.setPaid(true);
            investmentRepository.save(investment);
        }

        if (!player.isMissedNextSalary()) {
            player.setCash(player.getCash() + 2400000);
        } else {
            player.setMissedNextSalary(false);
        }

        player.setLoanBalance(player.getLoanBalance() * 1.10);

        player.setCurrentRound(player.getCurrentRound() + 1);

        playerService.savePlayer(player);
        return PlayerMapper.toResponse(player);
    }
}