package com.bancos.bancaBI.repository;
import com.bancos.bancaBI.entity.Cuenta;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface cuentaRepository extends JpaRepository<Cuenta,Long> {


    List<Cuenta> findByClienteDpiCliente(String dpiCliente);
    Optional<Cuenta> findByNumeroCuenta(String numeroCuenta);


}
