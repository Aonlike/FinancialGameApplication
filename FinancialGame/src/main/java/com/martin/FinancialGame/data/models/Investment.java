package com.martin.FinancialGame.data.models;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Data
@Document(collection = "investments")
@AllArgsConstructor
@NoArgsConstructor
public class Investment {
    @Id
    private String id;
    private String playerId;
    private double investedAmount;
    private double returnAmount;
    private int payoutRound;
    private boolean isPaid = false;

}
