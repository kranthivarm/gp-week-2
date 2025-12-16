package com.example.week2DoubleBookApi.Controllers;

import com.example.week2DoubleBookApi.Service.WithdrawalService;
import com.example.week2DoubleBookApi.DTOs.WithdrawalRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/withdrawals")
@RequiredArgsConstructor
public class WithdrawalController {

    private final WithdrawalService withdrawalService;

    @PostMapping
    public ResponseEntity<String> withdraw(@RequestBody WithdrawalRequest req) {
        withdrawalService.withdraw(req.accountId(), req.amount());
        return ResponseEntity.ok("Withdrawal successful");
    }
}
