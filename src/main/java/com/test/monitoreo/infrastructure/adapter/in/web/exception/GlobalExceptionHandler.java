package com.test.monitoreo.infrastructure.adapter.in.web.exception;

import com.test.monitoreo.shared.BaseResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.dao.DataAccessException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
@Slf4j
public class GlobalExceptionHandler {
    @ExceptionHandler(Exception.class)
    public ResponseEntity<BaseResponse<Object>> handleAllExceptions(Exception ex) {
        log.error("Error: {}", ex.getMessage(), ex);
        BaseResponse<Object> body = new BaseResponse<>(
                "ERROR",
                ex.getMessage()
        );
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(body);
    }

    // 2. Excepciones de parámetros inválidos
    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<BaseResponse<Object>> handleIllegalArgument(IllegalArgumentException ex) {
        BaseResponse<Object> body = new BaseResponse<>(
                "ERROR",
                ex.getMessage()
        );

        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(body);
    }

    // 3. Excepciones de base de datos
    @ExceptionHandler(DataAccessException.class)
    public ResponseEntity<BaseResponse<Object>> handleDataAccess(DataAccessException ex) {
        log.error("Error: {}", ex.getMessage(), ex);
        BaseResponse<Object> body = new BaseResponse<>(
                "ERROR",
                "Error de base de datos: " + ex.getMessage()
        );

        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(body);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ResponseEntity<?> handleValidationExceptions(
            MethodArgumentNotValidException ex) {

        Map<String, String> errors = new HashMap<>();
        ex.getBindingResult().getAllErrors().forEach((error) -> {
            String fieldName = ((FieldError) error).getField();
            String errorMessage = error.getDefaultMessage();
            errors.put(fieldName, errorMessage);
        });
        log.warn("[VALIDATION] {}", errors);
        BaseResponse<Object> body = new BaseResponse<>(
                "Error de validaciones",
                errors
        );

        // Retorna un 400 con los errores de campo
        return ResponseEntity.badRequest().body(body);
    }
}