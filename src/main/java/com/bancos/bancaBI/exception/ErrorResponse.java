package com.bancos.bancaBI.exception;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
public class ErrorResponse {
    private String mensaje;
    private int status;
    private String timesstamp;

}
