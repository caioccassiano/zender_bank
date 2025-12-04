package com.br.zender.zender_bank.dtos.user.requests;

import com.br.zender.zender_bank.entities.enums.UserRole;

import java.math.BigDecimal;

public record CreateUserDTO(
        String firstName,

        String lastName,

        String email,

        UserRole role,

        String password,

        BigDecimal balance
) {
}

