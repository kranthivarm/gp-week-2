package com.example.week2DoubleBookApi.Controllers;

import com.example.week2DoubleBookApi.Service.DepositService;
import com.example.week2DoubleBookApi.DTOs.DepositRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/deposits")
@RequiredArgsConstructor
public class DepositController {

    private final DepositService depositService;

    @PostMapping
    public ResponseEntity<String> deposit(@RequestBody DepositRequest req) {
        depositService.deposit(req.accountId(), req.amount());
        return ResponseEntity.ok("Deposit successful");
    }
}
