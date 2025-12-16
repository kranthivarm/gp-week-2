package com.example.week2DoubleBookApi.Repository;

import com.example.week2DoubleBookApi.Models.LedgerEntry;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

public interface LedgerRepository extends JpaRepository<LedgerEntry, UUID> {

    @Query("""
       SELECT COALESCE(SUM(
          CASE WHEN l.entryType = 'CREDIT' THEN l.amount
               ELSE -l.amount END), 0)
       FROM LedgerEntry l
       WHERE l.accountId = :accountId
    """)
    BigDecimal calculateBalance(UUID accountId);

    List<LedgerEntry> findByAccountIdOrderByCreatedAt(UUID accountId);
}



//echo "# gp-week-2" >> README.md
//git init
//git add README.md
//git commit -m "first commit"
//git branch -M main
//git remote add origin https://github.com/kranthivarm/gp-week-2.git
//git push -u origin main