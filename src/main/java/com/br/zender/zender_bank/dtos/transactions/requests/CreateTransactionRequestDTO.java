package com.br.zender.zender_bank.dtos.transactions.requests;

import com.br.zender.zender_bank.entities.enums.TransactionType;

import java.math.BigDecimal;
import java.util.UUID;

public record  CreateTransactionRequestDTO(
        UUID sender,
        UUID receiver,
        BigDecimal amount,
        TransactionType transactionType

) {
}



