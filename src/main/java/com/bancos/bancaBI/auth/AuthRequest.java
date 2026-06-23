package com.bancos.bancaBI.auth;

import lombok.Data;

@Data
public class AuthRequest {
    private String dpi;
    private String password;

}
