package com.br.zender.zender_bank.dtos.transactions.requests;

import com.br.zender.zender_bank.entities.User;

import java.math.BigDecimal;
import java.util.UUID;

public record TransferRequestDTO(
        UUID sender,
        UUID receiver,
        BigDecimal amount
) {
}


