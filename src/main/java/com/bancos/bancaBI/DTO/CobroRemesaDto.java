package com.bancos.bancaBI.DTO;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import org.springframework.cglib.core.Local;

import com.bancos.bancaBI.enums.EstadoRemesa;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class CobroRemesaDto {

    private String numeroRemesa;
    private String nombreRemitente;
    private BigDecimal montoRemesa;
    private EstadoRemesa estadoRemesa;

}
