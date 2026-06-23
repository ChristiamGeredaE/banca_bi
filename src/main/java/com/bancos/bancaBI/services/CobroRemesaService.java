package com.bancos.bancaBI.services;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bancos.bancaBI.DTO.CobroRemesaDto;
import com.bancos.bancaBI.DTO.EnviarRemesaDto;
import com.bancos.bancaBI.entity.CobroRemesa;
import com.bancos.bancaBI.enums.EstadoRemesa;
import com.bancos.bancaBI.excepciones.RemeseCobrada;
import com.bancos.bancaBI.repository.RemesaRepository;

import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
public class CobroRemesaService {
    @Autowired
    private RemesaRepository remesaRepository;

    public CobroRemesa cobrarRemesa(EnviarRemesaDto requestremesa) {
        ValidarMonto(requestremesa.getMontoRemesa());
        ValidarNumeroRemesa(requestremesa.getNumeroRemesa());
        CobroRemesa enviRemesa= verificacionDatosRemesa(requestremesa);
        log.info("Remesa enviada correctamente con numero: {}", enviRemesa.getNumeroRemesa());
        return remesaRepository.save(enviRemesa);


    }

    public void validacionesCobroRemesa(EnviarRemesaDto requestremesa) {
            
        CobroRemesa cobroRemesaExistente = remesaRepository.findByNumeroRemesa(requestremesa.getNumeroRemesa())
        .orElseThrow(()-> new RuntimeException("No se encontro una remesa con ese numero."));
        if (cobroRemesaExistente.getEstadoRemesa() == EstadoRemesa.COBRADA){
            throw new RemeseCobrada("La remesa ya ha sido cobrada");
        }
       

    }
    public CobroRemesa verificacionDatosRemesa (EnviarRemesaDto requestremesa) {
        CobroRemesa enviarRemesa = new CobroRemesa();
        enviarRemesa.setNumeroRemesa(requestremesa.getNumeroRemesa());
        enviarRemesa.setNombreRemitente(requestremesa.getNombreRemitente());
        enviarRemesa.setMontoRemesa(requestremesa.getMontoRemesa());
        enviarRemesa.setFechaCobro(LocalDateTime.now());
        enviarRemesa.setEstadoRemesa(requestremesa.getEstadoRemesa());
        return enviarRemesa;
        

    }
    public void ValidarMonto (BigDecimal montoRemesa) {
        if (montoRemesa == null || montoRemesa.compareTo(BigDecimal.ZERO) <= 0) {
            throw new RuntimeException("El monto debe ser mayor a cero");
        }
    }
    public void  ValidarNumeroRemesa (String numeroRemesa) {
        if (numeroRemesa == null || numeroRemesa.length() < 10 || numeroRemesa.length() > 12) {
            throw new RuntimeException("El numero de remesa debe tener entre 10 y 12 caracteres");
        }
    }
}
