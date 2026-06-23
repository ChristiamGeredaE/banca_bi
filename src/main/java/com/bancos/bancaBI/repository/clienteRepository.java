package com.bancos.bancaBI.repository;

import com.bancos.bancaBI.entity.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface clienteRepository extends JpaRepository<Cliente,String> {

    Optional<Cliente> findByDpiCliente(String dpi);


}

