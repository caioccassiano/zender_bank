package com.br.zender.zender_bank.dtos.transactions.responses;

import com.br.zender.zender_bank.entities.enums.TransactionType;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonIncludeProperties;

import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDateTime;
import java.util.UUID;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record TransactionResponseDTO(
        UUID transactionId,
        TransactionType type,
        BigDecimal amount,
        UUID sender,
        String senderName,
        UUID receiver,
        String receiverName,
        Instant date
) {
}
