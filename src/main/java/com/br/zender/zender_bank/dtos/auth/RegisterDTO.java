package com.br.zender.zender_bank.dtos.auth;

public record RegisterDTO(
        String firstName,
        String lastName,
        String email,
        String password
) {
}
