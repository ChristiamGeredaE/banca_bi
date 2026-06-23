package com.bancos.bancaBI.services;
import com.bancos.bancaBI.entity.Cliente;
import com.bancos.bancaBI.excepciones.CLIENTENOENCONTRADO;
import com.bancos.bancaBI.repository.clienteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class clienteService {
    @Autowired
    private clienteRepository ClienteRepository;
    @Autowired
    private PasswordEncoder passwordEncoder;

    //Visualizar los clientes registrados

    public List<Cliente> obtenerTodo() {
        return ClienteRepository.findAll();

    }
    

    public Cliente RegistrarCliente(Cliente cliente) {
        if (ClienteRepository.existsById(cliente.getDpiCliente())) {
            throw new RuntimeException("Cliente ya extiste");
        }

        cliente.setPassword(passwordEncoder.encode(cliente.getPassword()));
        return ClienteRepository.save(cliente);
    }

    // Filtrar cliente por DPI

    public Cliente buscarClienteporDpi(String dpi) {
        return ClienteRepository.findById(dpi)
                .orElseThrow(() -> new CLIENTENOENCONTRADO("Cliente no encontrado"));
    }
    // Proceso de actualizacion de datos del cliente  y verificacion si esta registrado

    public Cliente actualizarCliente(Cliente cliente) {
        if (!ClienteRepository.existsById(cliente.getDpiCliente())) {
            throw new CLIENTENOENCONTRADO("Cliente no encontrado");

        }
        return ClienteRepository.save(cliente);

    }
    //Proceso de eliminacion del cliente
    public void eliminarCliente(String dpi) {
        if (!ClienteRepository.existsById(dpi)) {
            throw new CLIENTENOENCONTRADO("Cliento no existe");
        }
        ClienteRepository.deleteById(dpi);
    }
}




