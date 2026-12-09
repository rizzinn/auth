package com.login.auth.dto.error;

import org.springframework.http.HttpStatus;

import java.util.HashMap;

public record ErrorRequestDTO(
        HttpStatus status,
        String message,
        HashMap<String, String> errors
) {}
