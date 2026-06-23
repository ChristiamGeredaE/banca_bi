package com.bancos.bancaBI.repository;

import com.bancos.bancaBI.entity.Cliente;
import com.bancos.bancaBI.entity.Pagos;
import com.bancos.bancaBI.entity.Transacciones;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface pagosRepository extends JpaRepository<Pagos,Long> {
    List <Pagos> findByreferenciaServi(String referencia);
    List<Pagos> findByCuenta_Id(Long id);

    Optional<Pagos> findById(Long id);
}
