package com.br.zender.zender_bank.dtos.transactions.responses;

import com.br.zender.zender_bank.entities.enums.TransactionType;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

public record TransferResponseDTO(
        UUID sender,
        String senderName,
        UUID receiver,
        String receiverName,
        BigDecimal amount,
        LocalDateTime dateTime,
        TransactionType transactionType
) {
}
