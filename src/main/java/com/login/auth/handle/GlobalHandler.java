package com.login.auth.handle;

import com.login.auth.dto.error.ErrorRequestDTO;
import com.login.auth.dto.error.ErrorResponseDTO;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalHandler {

    @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<ErrorResponseDTO> handleRuntimeException(RuntimeException ex) {
       ErrorResponseDTO error = new ErrorResponseDTO(
               HttpStatus.BAD_REQUEST,
               ex.getMessage()
       );

        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(error);
    }

    /*
    @ExceptionHandler()
    public ResponseEntity<ErrorRequestDTO>

     */
}
