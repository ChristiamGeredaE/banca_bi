package com.bancos.bancaBI.controller;


import com.bancos.bancaBI.entity.Pagos;
import com.bancos.bancaBI.entity.Transacciones;
import com.bancos.bancaBI.services.PagoService;
import com.bancos.bancaBI.services.transferenciaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@Controller
public class PagoviewController {

    @Autowired
    private PagoService pagoService;
    @Autowired
    private transferenciaService tansferenciaService;
    @GetMapping("/comprobante/{idpago}")
    public String comprobante(@PathVariable Long idpago, Model model) {
        Pagos pago = pagoService.obtenercomprobante(idpago);
        model.addAttribute("pago", pago);
        return "comprobante";
    }
    @GetMapping ("/comprobante/transferencia/{iddeposito}")
    public String boletadeposito(@PathVariable Long iddeposito,Model model){
        Transacciones transacciones = tansferenciaService.boletadedeposito(iddeposito);
        model.addAttribute("transacciones",transacciones);
        return "comprobanteDeposito";

    }
}