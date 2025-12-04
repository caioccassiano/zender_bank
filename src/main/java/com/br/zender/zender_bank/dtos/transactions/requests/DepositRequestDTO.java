package com.br.zender.zender_bank.dtos.transactions.requests;

import com.br.zender.zender_bank.entities.User;

import java.math.BigDecimal;
import java.util.UUID;

public record DepositRequestDTO(
        UUID receiver_id,
        BigDecimal amount
) {
}
