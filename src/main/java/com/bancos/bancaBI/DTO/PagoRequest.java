package com.bancos.bancaBI.DTO;

import com.bancos.bancaBI.enums.tiposPagos;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter

public class PagoRequest {

    public String referencia;
    public Long  cuentaId;
    public BigDecimal monto;
    public tiposPagos TiposPagos;
    public String datosPago;
}
