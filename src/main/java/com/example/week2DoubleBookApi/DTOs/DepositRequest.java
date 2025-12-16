package com.example.week2DoubleBookApi.DTOs;

//package com.example.week2DoubleBookApi.dto;

import java.math.BigDecimal;
import java.util.UUID;

public record DepositRequest(
        UUID accountId,
        BigDecimal amount
) {}
