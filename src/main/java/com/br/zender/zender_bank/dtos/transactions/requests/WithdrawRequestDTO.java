package com.br.zender.zender_bank.dtos.transactions.requests;

import java.math.BigDecimal;
import java.util.UUID;

public record WithdrawRequestDTO(
        UUID id,
        BigDecimal amount
) {
}
