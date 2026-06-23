package com.bancos.bancaBI.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.bancos.bancaBI.entity.CobroRemesa;

@Repository
public interface RemesaRepository extends JpaRepository<CobroRemesa,Long>{
    Optional <CobroRemesa> findByNumeroRemesa(String numeroRemesa);
    

}
