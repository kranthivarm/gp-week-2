package com.example.week2DoubleBookApi.Repository;

import com.example.week2DoubleBookApi.Models.Account;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface AccountRepository extends JpaRepository<Account, UUID> {}

