package com.bancos.bancaBI.excepciones;

public class CUENTANOENCONTRADA extends RuntimeException {
    public CUENTANOENCONTRADA(String message) {
        super(message);
    }
}
