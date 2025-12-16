package com.example.week2DoubleBookApi.Service;

import com.example.week2DoubleBookApi.Models.LedgerEntry;
import com.example.week2DoubleBookApi.Models.Transaction;
import com.example.week2DoubleBookApi.Repository.LedgerRepository;
import com.example.week2DoubleBookApi.Repository.TransactionRepository;
import com.example.week2DoubleBookApi.enums.EntryType;
import com.example.week2DoubleBookApi.enums.TransactionStatus;
import com.example.week2DoubleBookApi.enums.TransactionType;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class DepositService {

    private final TransactionRepository txRepo;
    private final LedgerRepository ledgerRepo;

    @Transactional
    public void deposit(UUID accountId, BigDecimal amount) {

        Transaction tx = new Transaction();
        tx.setType(TransactionType.DEPOSIT);
        tx.setStatus(TransactionStatus.PENDING);
        txRepo.save(tx);

        ledgerRepo.save(new LedgerEntry(
                accountId,
                tx.getId(),
                EntryType.CREDIT,
                amount
        ));

        tx.setStatus(TransactionStatus.COMPLETED);
        txRepo.save(tx);
    }
}
