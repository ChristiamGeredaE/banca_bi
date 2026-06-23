package com.bancos.bancaBI.excepciones;

public class ExceptionSaldoInsuficiente extends RuntimeException {
    public ExceptionSaldoInsuficiente(String message) {
        super(message);
    }
}
