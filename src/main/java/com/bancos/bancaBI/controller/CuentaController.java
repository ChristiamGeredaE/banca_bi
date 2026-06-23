package com.bancos.bancaBI.controller;

import com.bancos.bancaBI.entity.Cuenta;
import com.bancos.bancaBI.services.cuentaService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping ("/api/cuentas")
@CrossOrigin(origins = "http://localhost:5173")
public class CuentaController {
    @Autowired
    private cuentaService CuentaService;

    @PostMapping("/registrar/{dpi}")
    public ResponseEntity<?> CrearCuenta(@PathVariable String dpi,@Valid @RequestBody Cuenta cuenta) {
        Cuenta crearcuenta = CuentaService.registrarCuenta(dpi, cuenta);
        return ResponseEntity.status(HttpStatus.CREATED).body(crearcuenta);

    }

    @GetMapping("/{dpi}")
    public ResponseEntity<List<Cuenta>> CuentaDpi(@PathVariable String dpi) {
        List<Cuenta> HistorialdeCuentas  = CuentaService.cuentasporCliente(dpi);
        if (HistorialdeCuentas.isEmpty()){
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(HistorialdeCuentas);

    }
    @GetMapping("/search/{id}")
    public ResponseEntity<?> searchclienteid (@PathVariable Long id){
        Cuenta cuenta = CuentaService.buscarporid(id);
        if (cuenta == null){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Cliente no encontrado");
        }
        return  ResponseEntity.ok(cuenta);
    }
    @DeleteMapping ("/delete/{id}")
    public ResponseEntity<?>deleteClient (@PathVariable Long id){
        CuentaService.eliminarCuenta(id);
        return ResponseEntity.ok("Cliente eliminado correctamente");
    }
}
