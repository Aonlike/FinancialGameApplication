package com.martin.FinancialGame.data.models;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "game_rounds")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class GameRound {
@Id
private String id;
private String playerId;
private int roundNumber;
private String rentType;
private double rentCost;
private double survivalCost = 700000.0;
private double loanPaidThisRound = 0.0;
private int diceRoll = 0;
private String eventDescription = "";
private double salaryReceived = 0.0;
private double cashAtStartOfRound;
private double cashAtEndOfRound;
private double netWorthAtEnd;
}
