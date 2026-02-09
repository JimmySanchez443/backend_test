package com.ms.movimientos.exception;

import com.ms.movimientos.dto.ApiResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ApiResponse<Object>> handleNotFound(ResourceNotFoundException ex) {
        ApiResponse<Object> body = ApiResponse.builder()
                .exito(false)
                .mensaje(ex.getMessage())
                .datos(null)
                .build();
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(body);
    }

    @ExceptionHandler(BusinessException.class)
    public ResponseEntity<ApiResponse<Object>> handleBusiness(BusinessException ex) {
        ApiResponse<Object> body = ApiResponse.builder()
                .exito(false)
                .mensaje(ex.getMessage())
                .datos(null)
                .build();
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(body);
    }

    @ExceptionHandler(SaldoNoDisponibleException.class)
    public ResponseEntity<ApiResponse<Object>> saldoNoDisponible(SaldoNoDisponibleException ex) {
        ApiResponse<Object> body = ApiResponse.builder()
                .exito(false)
                .mensaje(ex.getMessage())
                .datos(null)
                .build();
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(body); // o CONFLICT
    }


    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiResponse<Object>> handleGeneral(Exception ex) {
        ApiResponse<Object> body = ApiResponse.builder()
                .exito(false)
                .mensaje("Error interno del servidor")
                .datos(null)
                .build();
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(body);
    }

}