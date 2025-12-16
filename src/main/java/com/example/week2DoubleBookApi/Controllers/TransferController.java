package com.example.week2DoubleBookApi.Controllers;

import com.example.week2DoubleBookApi.Service.TransactionService;
import com.example.week2DoubleBookApi.enums.TransferRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/transfers")
@RequiredArgsConstructor
public class TransferController {

    private final TransactionService txService;

    @PostMapping
    public ResponseEntity<?> transfer(@RequestBody TransferRequest req) {
        txService.transfer(req.from(), req.to(), req.amount());
        return ResponseEntity.ok("Transfer successful");
    }
}
