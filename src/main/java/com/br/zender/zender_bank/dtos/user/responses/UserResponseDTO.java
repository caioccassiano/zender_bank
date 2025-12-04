package com.br.zender.zender_bank.dtos.user.responses;

import com.br.zender.zender_bank.entities.enums.UserRole;
import com.br.zender.zender_bank.entities.enums.UserStatus;

import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDateTime;
import java.util.UUID;

public record UserResponseDTO(
        UUID id,
        String firstName,
        String lastName,
        UserRole role,
        String email,
        UserStatus status,
        BigDecimal balance,
        Instant createdAt
) {
}
