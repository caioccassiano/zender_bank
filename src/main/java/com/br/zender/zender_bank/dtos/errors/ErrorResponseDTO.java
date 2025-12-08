package com.br.zender.zender_bank.dtos.errors;

public record ErrorResponseDTO(
        long timestamp,
        int status,
        String error,
        String message

){}
