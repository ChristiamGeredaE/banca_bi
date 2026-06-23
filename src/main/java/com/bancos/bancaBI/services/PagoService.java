package com.bancos.bancaBI.services;

import com.bancos.bancaBI.DTO.PagoRequest;
import com.bancos.bancaBI.entity.Cliente;
import com.bancos.bancaBI.entity.Cuenta;
import com.bancos.bancaBI.entity.Pagos;
import com.bancos.bancaBI.enums.tiposPagos;
import com.bancos.bancaBI.excepciones.CUENTANOENCONTRADA;
import com.bancos.bancaBI.excepciones.ExceptionReferenciaNoEncontrada;
import com.bancos.bancaBI.excepciones.ExceptionSaldoInsuficiente;
import com.bancos.bancaBI.repository.cuentaRepository;
import com.bancos.bancaBI.repository.pagosRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Service
public class PagoService {
    @Autowired
    private cuentaRepository CuentaRepository;
    @Autowired
    private pagosRepository PagoRepository;

    @Transactional
    //Proceso para realizar pagos.
    public Pagos realizarpago(PagoRequest request) {
        if (request.monto == null || request.monto.compareTo(BigDecimal.ZERO) <= 0) {
            throw new RuntimeException("El monto debe ser mayor a cero");
        }
        validarServicio(request.getReferencia(),request.getTiposPagos(),request);
        //Validacion de la cuenta , tanto como saldo
        Cuenta cuenta = CuentaRepository.findById(request.getCuentaId())
                .orElseThrow(() -> new CUENTANOENCONTRADA("Cuenta no encontrada"));
        if (cuenta.getSaldo().compareTo(request.getMonto()) < 0) {
            throw new ExceptionSaldoInsuficiente("Saldo insuficiente en la Cuenta");
        }

        cuenta.setSaldo(cuenta.getSaldo().subtract(request.getMonto()));
        CuentaRepository.save(cuenta);
        Pagos nuevoPago = new Pagos();
        nuevoPago.setReferenciaServi(request.referencia);
        nuevoPago.setMontoservi(request.getMonto());
        nuevoPago.setTipos_Pagos(request.getTiposPagos());
        nuevoPago.setDatosPago(request.getDatosPago());
        nuevoPago.setCuenta(cuenta);
        nuevoPago.setFechaPago(LocalDateTime.now());
        nuevoPago.setCodigoAut(UUID.randomUUID().toString());
        return PagoRepository.save(nuevoPago);
    }
        //Metodo pra validar el servicio a pagar 
    private void validarServicio(String referencia, tiposPagos TiposPagos, PagoRequest request) {
        switch (TiposPagos) {
            case LUZ -> {


                if (!referencia.matches("\\d{7}")) {
                    throw new RuntimeException("El " + TiposPagos.getCamposRequeridos() + "Debe tener 7 digitos, solo numeros");

                }
            }
            case AGUA -> {
                if (!referencia.matches("A\\d{5}")) {
                    throw new RuntimeException("El formato de  " + TiposPagos.getCamposRequeridos() + "Debe tener 5 digitos");

                }

            }
            case INTERNET -> {
                if (!referencia.matches("C[a-zA-Z0-9]{7,13}")) {
                    throw new RuntimeException("El " + TiposPagos.getCamposRequeridos() + "Debe iniciar con C y debe contener entre 7 y 13 caracteres");
                }
            }
            case TELEFONIA -> {
                if (referencia.length() != 8) {
                    throw new RuntimeException("El " + TiposPagos.getCamposRequeridos()+ "Debe contener 8 digitos");
                }
                
            }
            case UNIVERSIDAD -> {
               
    System.out.println(">>> datosPago: [" + request.getDatosPago() + "]"); // 👈
    String[] partes = request.getDatosPago().split("-");
    System.out.println(">>> partes.length: " + partes.length); // 
               
                //valida los campos requeridos , carnet, semestre y mes
               
                if (partes.length != 3) {
                    throw new RuntimeException("El formato de " + TiposPagos.getCamposRequeridos() + "Debe ser: carnet-semestre-mes");
                }
                
                 
                //recorre los campos requeridos y valida cada uno 
                String carnet = partes[0];
                String semestre = partes[1];
                String mes = partes[2];


                if (!carnet.matches("\\d{9}")) {
                    throw new RuntimeException("El carnet debe contener 9 digitos");
                }
                if (!semestre.matches("([1-9]|10)")) {
                    throw new RuntimeException("    El semestre debe ser un numero entre 1 y 10");
                }
               if (!mes.matches("(?i)enero|febrero|marzo|abril|mayo|junio|julio|agosto|septiembre|octubre|noviembre|diciembre")){
                    throw new RuntimeException("El mes debe ser un nombre de mes valido");
                }
            }
            }

        }

        //Metodo para ver el historial de pagos por cuenta
    

    public List<Pagos> verHistorial(Long cuentaid) {
        if (!CuentaRepository.existsById(cuentaid)) {
            throw new CUENTANOENCONTRADA("Cuenta no encontrada");
        } else {
            List<Pagos> historial = PagoRepository.findByCuenta_Id(cuentaid);
            historial.forEach(p -> System.out.println(
                    "Referencia del Servicio : " + p.getReferenciaServi() +
                            "Monto del servico : " + p.getMontoservi() +
                            "Fecha de pago : " + p.getFechaPago() +
                            "Codigo Aut :" + p.getCodigoAut() +
                            "Tipo : " + p.getTipos_Pagos()

            ));
            return historial;

        }


    }
    //Proceso pra generar comprobante de pago

    public Pagos obtenercomprobante(Long idpago) {


        Pagos pago = PagoRepository.findById(idpago)
                .orElseThrow(() -> new RuntimeException("Pago no encontrado con id: " + idpago));


        return pago;
    }

}
