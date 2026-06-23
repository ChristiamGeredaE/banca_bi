package com.bancos.bancaBI.repository;

import com.bancos.bancaBI.entity.Cuenta;
import com.bancos.bancaBI.entity.Transacciones;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface transferenciaRepository extends JpaRepository<Transacciones, Long> {


    List<Transacciones> findByCuentaId(Long id);

}
