package com.login.auth.dto.error;


import org.springframework.http.HttpStatus;
import org.springframework.validation.FieldError;

public record ErrorResponseDTO (
        HttpStatus status,
        String message
) {}
