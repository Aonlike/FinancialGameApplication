package com.martin.FinancialGame.data.models;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "Players")
@Data
@AllArgsConstructor
@NoArgsConstructor


public class Player {
    @Id
    private String id;
    private String name = "Martin";
    private double cash = 2400000.0;
    private double loanBalance = 1500000.0;
    private int creditScore = 500;
    private int currentRound = 0;
    private String rentType;
    private boolean missedNextSalary = false;
}
