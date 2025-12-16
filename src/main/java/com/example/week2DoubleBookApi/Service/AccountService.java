package com.example.week2DoubleBookApi.Service;

import com.example.week2DoubleBookApi.Models.Account;
import com.example.week2DoubleBookApi.Repository.AccountRepository;
import com.example.week2DoubleBookApi.Repository.LedgerRepository;
import com.example.week2DoubleBookApi.enums.AccountStatus;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class AccountService {

    private final AccountRepository accountRepo;
    private final LedgerRepository ledgerRepo;

    public Account createAccount(Account account) {
        account.setStatus(AccountStatus.ACTIVE);
        return accountRepo.save(account);
    }

    public BigDecimal getBalance(UUID accountId) {
        return ledgerRepo.calculateBalance(accountId);
    }
}
