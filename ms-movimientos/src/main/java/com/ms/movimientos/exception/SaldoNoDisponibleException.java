package com.ms.movimientos.exception;

public class SaldoNoDisponibleException extends RuntimeException{
    public SaldoNoDisponibleException(String message) {
        super(message);
    }
}
