package com.login.auth.dto.error;

import org.springframework.http.HttpStatus;

import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

public record ErrorRequestDTO(
        int status,
        LocalDateTime timestamp,
        String message,
        Map<String, String> errors
) {}
