package com.example.week2DoubleBookApi.Repository;

import com.example.week2DoubleBookApi.Models.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface TransactionRepository extends JpaRepository<Transaction, UUID> {}

