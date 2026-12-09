
package com.login.auth.dto.error;


import org.springframework.http.HttpStatus;
import org.springframework.validation.FieldError;

import java.sql.Timestamp;
import java.time.LocalDateTime;

public record ErrorResponseDTO (
        int status,
        LocalDateTime timestamp,
        String message
) {}
