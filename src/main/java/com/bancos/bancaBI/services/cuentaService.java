package com.bancos.bancaBI.services;

import com.bancos.bancaBI.entity.Cliente;
import com.bancos.bancaBI.entity.Cuenta;
import com.bancos.bancaBI.excepciones.CLIENTENOENCONTRADO;
import com.bancos.bancaBI.excepciones.CUENTANOENCONTRADA;
import com.bancos.bancaBI.repository.clienteRepository;
import com.bancos.bancaBI.repository.cuentaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class cuentaService {
    @Autowired
    private clienteRepository ClienteRepository;
    @Autowired
    private cuentaRepository CuentaRepository;
    //Proceso de registro de cuenta y verificacion si el cliente existe
    public Cuenta registrarCuenta (String dpi,Cuenta cuenta){
        Cliente encontrado= ClienteRepository.findById(dpi)
                .orElseThrow(()-> new CLIENTENOENCONTRADO("Cliente no encontrado"));
        cuenta.setCliente(encontrado);
        return  CuentaRepository.save(cuenta);





    }
    // Filtrado de cuentas por cliente con dpi (dni);
    public List<Cuenta> cuentasporCliente (String dpi){

        if(!ClienteRepository.existsById(dpi)){
            throw new CLIENTENOENCONTRADO("Cliente no encontrado");

        }else {
            List<Cuenta> listar = CuentaRepository.findByClienteDpiCliente(dpi);
            listar.forEach(p->System.out.println(
                    "NumeroCuenta: " + p.getNumeroCuenta()+
                            "DPI: " + p.getCliente().getDpiCliente() +
                            "Saldo :"+ p.getSaldo()+
                            "TIpo :" + p.getTipo_Cuenta()

            ));
            return listar;
            }

        }
        //Busqueda de cuenta por id
        public Cuenta buscarporid (Long id) {

            Cuenta buscar = CuentaRepository.findById(id)
                    .orElseThrow(() -> new CUENTANOENCONTRADA("Cuenta no encontrada"));

            return buscar;
        }
        //Proceso de eliminacion de cuenta por id
        public void eliminarCuenta (Long id){
            Cuenta eliminar = CuentaRepository.findById(id)
                    .orElseThrow(()->new CUENTANOENCONTRADA("Cuenta no encontrada"));
                CuentaRepository.delete(eliminar);
        }


        }


