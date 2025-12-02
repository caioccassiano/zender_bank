package com.br.zender.zender_bank.dtos.user.responses;

import com.br.zender.zender_bank.entities.enums.UserStatus;

import java.util.UUID;

public record CreateUserResponseDTO(
        UUID id,
        String firstName,
        String lastName,
        UserStatus status

) {
}
