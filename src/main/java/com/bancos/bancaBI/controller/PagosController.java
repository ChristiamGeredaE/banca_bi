package com.bancos.bancaBI.controller;

import com.bancos.bancaBI.DTO.PagoRequest;
import com.bancos.bancaBI.entity.Pagos;
import com.bancos.bancaBI.services.PagoService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping ("api/pasarelapagos")
public class PagosController {
    @Autowired
    private PagoService pagoService;
    @PostMapping ("/realizarpago")
    public ResponseEntity <Pagos> realizarPago (@Valid @RequestBody PagoRequest request) {

        Pagos pagoRealizado = pagoService.realizarpago(request);
        return ResponseEntity.ok(pagoRealizado);
    }
    @GetMapping("/cuentas/{cuentaid}/verhistorial")
    public  ResponseEntity<List<Pagos>> historial (@PathVariable Long cuentaid){
        List<Pagos> verHistorial = pagoService.verHistorial(cuentaid);
        if (verHistorial.isEmpty()){
            return ResponseEntity.noContent().build();
        }
        return  ResponseEntity.ok(verHistorial);


    }
    @GetMapping ("/comprobantePago/{idpago}")
    public ResponseEntity<?> comprobanpago (@PathVariable Long idpago){
        Pagos pago = pagoService.obtenercomprobante(idpago);
        return ResponseEntity.ok(pago);
    }


}
