package com.br.zender.zender_bank.dtos.transactions.requests;

import java.util.UUID;

public record GetUserTransactionsDTO(
        UUID userId
) {
}
