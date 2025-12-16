package com.example.week2DoubleBookApi.Models;

import com.example.week2DoubleBookApi.enums.AccountStatus;
import com.example.week2DoubleBookApi.enums.AccountType;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.Instant;
import java.util.UUID;

@Entity
@Table(name = "accounts")
@Getter
@Setter
public class Account {

    @Id
    @GeneratedValue
    private UUID id;

    private UUID userId;

    @Enumerated(EnumType.STRING)
    private AccountType accountType;

    private String currency;

    @Enumerated(EnumType.STRING)
    private AccountStatus status;

    private Instant createdAt = Instant.now();
}
