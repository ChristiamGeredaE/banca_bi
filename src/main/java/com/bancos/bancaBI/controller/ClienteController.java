package com.bancos.bancaBI.controller;

import com.bancos.bancaBI.entity.Cliente;
import com.bancos.bancaBI.services.clienteService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping ("/api/clientes")
@CrossOrigin(origins = "http://localhost:5173")
public class ClienteController {
    @Autowired
            private clienteService ClienteService;
@PostMapping("/registrar")
public ResponseEntity<?> registrar (@Valid @RequestBody Cliente cliente){
    Cliente nuevo = ClienteService.RegistrarCliente(cliente);

    return ResponseEntity.status(HttpStatus.CREATED).body(nuevo);
}
@GetMapping
    public ResponseEntity<List<Cliente>>listarCliente(){
    List<Cliente>clientes = ClienteService.obtenerTodo();
    return ResponseEntity.ok(clientes);
}
@GetMapping ("{dpi}")
    public ResponseEntity<?> buscarporDpi (@PathVariable String dpi){
    Cliente buscarporDpi = ClienteService.buscarClienteporDpi(dpi);
    return ResponseEntity.ok(buscarporDpi);
}
@PutMapping ("/put/{dpi}")
    public ResponseEntity<?>actualizarDatos (@PathVariable String dpi,@Valid @RequestBody Cliente cliente){
    cliente.setDpiCliente(dpi);
    Cliente put  = ClienteService.actualizarCliente(cliente);
    return  ResponseEntity.ok(put);

}
@DeleteMapping ("/delete/{dpi}")
    public ResponseEntity<?>Delete (@PathVariable String dpi){
    ClienteService.eliminarCliente(dpi);
    return ResponseEntity.ok("Cliente eliminado Correctamente");
}


}
