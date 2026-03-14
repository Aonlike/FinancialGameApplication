package com.martin.FinancialGame.dtos.responses;

public record RollResponse( PlayerResponse player,
                            int diceRoll,
                            String eventDescription
                            ) {}
