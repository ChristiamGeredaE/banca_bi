package com.bancos.bancaBI.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.bancos.bancaBI.DTO.CobroRemesaDto;
import com.bancos.bancaBI.DTO.EnviarRemesaDto;
import com.bancos.bancaBI.entity.CobroRemesa;
import com.bancos.bancaBI.services.CobroRemesaService;

@RestController
@RequestMapping ("/api/cobro-remesa")
public class CobroRemesaController {
    private CobroRemesaService cobroRemesaService;
    public CobroRemesaController(CobroRemesaService cobroRemesaService) {
        this.cobroRemesaService = cobroRemesaService;
    }
    @PostMapping ("/cobrar")
    public ResponseEntity<CobroRemesa> cobrarRemesa(@RequestBody EnviarRemesaDto requestremesa) {
        CobroRemesa cobroRemesa = cobroRemesaService.cobrarRemesa(requestremesa);
        return ResponseEntity.ok(cobroRemesa);
        
    }

}
