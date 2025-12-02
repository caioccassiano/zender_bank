package com.br.zender.zender_bank.dtos.user.requests;

import java.math.BigDecimal;

public record CreateUserDTO(
        String firstName,

        String lastName,

        String email,

        String password,

        BigDecimal balance
) {
}

