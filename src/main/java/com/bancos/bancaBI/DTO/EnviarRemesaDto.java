package com.bancos.bancaBI.DTO;

import java.math.BigDecimal;

import com.bancos.bancaBI.enums.EstadoRemesa;
import com.bancos.bancaBI.repository.pagosRepository;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class EnviarRemesaDto {
    private String numeroRemesa;
    private String nombreRemitente;
    private BigDecimal montoRemesa;
    private EstadoRemesa estadoRemesa;
  
  


}
