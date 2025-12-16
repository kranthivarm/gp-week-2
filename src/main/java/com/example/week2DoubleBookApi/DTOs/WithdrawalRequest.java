package com.example.week2DoubleBookApi.DTOs;


import java.math.BigDecimal;
import java.util.UUID;

public record WithdrawalRequest(
        UUID accountId,
        BigDecimal amount
) {}
