package com.martin.FinancialGame.controllers;

import com.martin.FinancialGame.data.models.Investment;
import com.martin.FinancialGame.dtos.requests.InvestmentRequest;
import com.martin.FinancialGame.dtos.responses.InvestmentResponse;
import com.martin.FinancialGame.services.InvestmentService;
import com.martin.FinancialGame.utils.mappers.InvestmentMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/investments")
@CrossOrigin(origins = "http://localhost:5173")
@RequiredArgsConstructor
public class InvestmentController {
    private final InvestmentService investmentService;
    @PostMapping
    public ResponseEntity<InvestmentResponse> createInvestment(@RequestBody InvestmentRequest request) {

        Investment investment = new Investment();
        investment.setPlayerId(request.getPlayerId());
        investment.setInvestedAmount(request.getInvestedAmount());
        investment.setReturnAmount(request.getReturnAmount());
        investment.setPayoutRound(request.getPayoutRound());
        investment.setPaid(false);

        Investment savedInvestment = investmentService.saveInvestment(investment);

        InvestmentResponse response = InvestmentMapper.toResponse(savedInvestment);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/player/{playerId}")
    public List<InvestmentResponse> getAllInvestments(@PathVariable String playerId) {
        List<InvestmentResponse>allInvestments=investmentService.getAllInvestments(playerId);
        return allInvestments;
    }

    @GetMapping("/test")
    public String test() {
        return "InvestmentController is working correctly!";
    }
}
