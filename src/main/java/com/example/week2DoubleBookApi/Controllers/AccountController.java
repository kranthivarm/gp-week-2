package com.example.week2DoubleBookApi.Controllers;

import com.example.week2DoubleBookApi.Models.Account;
import com.example.week2DoubleBookApi.Models.LedgerEntry;
import com.example.week2DoubleBookApi.Repository.LedgerRepository;
import com.example.week2DoubleBookApi.Service.AccountService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/accounts")
@RequiredArgsConstructor
public class AccountController {

    private final AccountService accountService;
    private final LedgerRepository ledgerRepo;

    @PostMapping
    public Account create(@RequestBody Account account) {
        return accountService.createAccount(account);
    }

    @GetMapping("/{id}")
    public Map<String, Object> get(@PathVariable UUID id) {
        BigDecimal balance = accountService.getBalance(id);
        return Map.of("accountId", id, "balance", balance);
    }

    @GetMapping("/{id}/ledger")
    public List<LedgerEntry> ledger(@PathVariable UUID id) {
        return ledgerRepo.findByAccountIdOrderByCreatedAt(id);
    }
}
