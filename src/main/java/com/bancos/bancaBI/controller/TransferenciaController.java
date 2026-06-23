package com.bancos.bancaBI.controller;

import com.bancos.bancaBI.entity.Cuenta;
import com.bancos.bancaBI.entity.Transacciones;
import com.bancos.bancaBI.excepciones.CUENTANOENCONTRADA;
import com.bancos.bancaBI.services.cuentaService;
import com.bancos.bancaBI.services.transferenciaService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

//Creacion de la api, transferencia
@RestController
@RequestMapping ("api/transferencia")
@CrossOrigin(origins = "http://localhost:5173")
public class TransferenciaController {
    @Autowired
    private cuentaService CuentaService;
    @Autowired
    private transferenciaService TransferenciaService;

    @PostMapping("/{id}/deposito")
    public ResponseEntity<?> deposito(@PathVariable Long id, @Valid @RequestBody Transacciones transacciones) {
        Transacciones resultado = TransferenciaService.Deposito(id, transacciones);
        return ResponseEntity.status(HttpStatus.CREATED).body(resultado);
    }

    @PostMapping("/{id}/retiro")
    public ResponseEntity<?> Retirar(@PathVariable Long id, @Valid @RequestBody Transacciones transacciones) {
        Transacciones retiro = TransferenciaService.Retiro(id, transacciones);
        return ResponseEntity.status(HttpStatus.CREATED).body(retiro);
    }

    @GetMapping("{id}/historial")
    public ResponseEntity<?> VerHistorial(@PathVariable Long id) {
        List<Transacciones> historial = TransferenciaService.verHistorial(id);
        return ResponseEntity.ok(historial);
    }

    @PostMapping("/{id}/transferir-a/{numeroCuentaDestino}")
    public ResponseEntity<?> transferencia(@PathVariable Long id, @PathVariable String numeroCuentaDestino, @Valid @RequestBody Transacciones transferencia) {
        Transacciones enviada = TransferenciaService.transferencia(id, numeroCuentaDestino, transferencia);
        return ResponseEntity.ok(enviada);
    }
}













