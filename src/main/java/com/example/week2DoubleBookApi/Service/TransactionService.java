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
public class TransactionService {

    private final TransactionRepository txRepo;
    private final LedgerRepository ledgerRepo;

    @Transactional
    public void transfer(UUID from, UUID to, BigDecimal amount) {

        BigDecimal balance = ledgerRepo.calculateBalance(from);
        if (balance.compareTo(amount) < 0) {
            throw new IllegalStateException("Insufficient funds");
        }

        Transaction tx = new Transaction();
        tx.setType(TransactionType.TRANSFER);
//        tx.PENDING(TransactionStatus.PENDING);
        tx.setStatus(TransactionStatus.PENDING);
        txRepo.save(tx);

        // Debit source
        ledgerRepo.save(new LedgerEntry(
                from, tx.getId(), EntryType.DEBIT, amount));

        // Credit destination
        ledgerRepo.save(new LedgerEntry(
                to, tx.getId(), EntryType.CREDIT, amount));

        tx.setStatus(TransactionStatus.COMPLETED);
        txRepo.save(tx);
    }
}
