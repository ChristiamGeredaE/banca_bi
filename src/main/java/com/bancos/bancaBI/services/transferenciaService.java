    package com.bancos.bancaBI.services;

    import com.bancos.bancaBI.entity.Cuenta;
    import com.bancos.bancaBI.entity.Pagos;
    import com.bancos.bancaBI.entity.Transacciones;
    import com.bancos.bancaBI.enums.tipo;
    import com.bancos.bancaBI.excepciones.CUENTANOENCONTRADA;
    import com.bancos.bancaBI.repository.clienteRepository;
    import com.bancos.bancaBI.repository.cuentaRepository;
    import com.bancos.bancaBI.repository.transferenciaRepository;
    import jakarta.transaction.Transactional;
    import org.springframework.beans.factory.annotation.Autowired;
    import org.springframework.stereotype.Service;

    import java.math.BigDecimal;
    import java.time.LocalDateTime;
    import java.time.format.DateTimeFormatter;
    import java.util.List;

    @Service
    public class transferenciaService {
        @Autowired
        private clienteRepository ClienteRepository;
        @Autowired
        private cuentaRepository CuentaRepository;
        @Autowired
        private transferenciaRepository TransferenciaRepository;

        //Metodo para realizar deposito
        @Transactional
        public Transacciones Deposito(Long id, Transacciones transacciones) {

            Cuenta cuenta = CuentaRepository.findById(id)
                    .orElseThrow(() -> new CUENTANOENCONTRADA("Cuenta no encontrada"));
            BigDecimal monto = transacciones.getMonto();


            if (monto.compareTo(BigDecimal.ZERO) <= 0) {
                throw new RuntimeException("El  monto debe ser mayor a cero");
            }
            BigDecimal nuevosaldo = cuenta.getSaldo().add(monto);
            cuenta.setSaldo(nuevosaldo);
            transacciones.setCuenta(cuenta);
            transacciones.setTipos(tipo.DEPOSITO);
            System.out.println("Deposito exitoso");
            return TransferenciaRepository.save(transacciones);


        }
        //Metodo para realizar retiro

        @Transactional
        public Transacciones Retiro(Long id, Transacciones transacciones) {
            Cuenta cuenta = CuentaRepository.findById(id)
                    .orElseThrow(() -> new CUENTANOENCONTRADA("Cuenta no encontrada"));

            BigDecimal monto = transacciones.getMonto();


            cuenta.setSaldo(cuenta.getSaldo().subtract(monto));
            transacciones.setCuenta(cuenta);
            transacciones.setTipos(tipo.RETIRO);


            return TransferenciaRepository.save(transacciones);
        }
        // Proceso para ver el historial de transacciones

        public List<Transacciones> verHistorial(Long id) {
            if (!CuentaRepository.existsById(id)) {
                throw new CUENTANOENCONTRADA("Cuenta no encontrada");
            } else {
                List<Transacciones> historial = TransferenciaRepository.findByCuentaId(id);
                historial.forEach(p -> System.out.println(
                        "Fecha: " + p.getFecha() +
                                "|Monto: " + p.getMonto() +
                                "|Tipo:" + p.getTipos()

                ));
                return historial;
            }
        }
        //Metodo para relizar transferencias entre cuentas , validando que no se pueda transferir a el mismo

        @Transactional
        public Transacciones transferencia(Long id, String numeroCuentaDestino, Transacciones transferencia) {

            Cuenta cuentaorigen = CuentaRepository.findById(id)
                    .orElseThrow(() -> new CUENTANOENCONTRADA("Cuenta origen no encontrada"));
            Cuenta cuentadestino = CuentaRepository.findByNumeroCuenta(numeroCuentaDestino)
                    .orElseThrow(() -> new IllegalArgumentException("Cuenta destino no encontrada"));
            if (cuentaorigen.getNumeroCuenta().equals(cuentadestino.getNumeroCuenta())){
                throw new IllegalArgumentException("No puedes transferirte a ti mismo");

            }


            BigDecimal monto = transferencia.getMonto();

            // Validaciones
            if (monto.compareTo(BigDecimal.ZERO)<=0) throw new RuntimeException("Monto inválido");
            if (cuentaorigen.getSaldo().compareTo(monto)<0) throw new RuntimeException("FONDOS INSUFICIENTES");


            cuentaorigen.setSaldo(cuentaorigen.getSaldo().subtract(monto));
            cuentadestino.setSaldo(cuentadestino.getSaldo().add(monto));

            String fechaActual = LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm"));


            Transacciones ctorigen = new Transacciones();
            ctorigen.setMonto(monto);
            ctorigen.setCuenta(cuentaorigen);
            ctorigen.setFecha(fechaActual);
            ctorigen.setTipos(tipo.TRANSFERENCIA);
            ctorigen.setMensaje("TRANSFERENCIA ENVIADA A: " + numeroCuentaDestino);


            Transacciones ctdestino = new Transacciones();
            ctdestino.setMonto(monto);
            ctdestino.setCuenta(cuentadestino);
            ctdestino.setFecha(fechaActual);
            ctdestino.setTipos(tipo.TRANSFERENCIA); 
            ctdestino.setMensaje("Bi-Movil: Credito por Q" + monto + " de cuenta " + cuentaorigen.getNumeroCuenta());


            TransferenciaRepository.save(ctdestino);
            return TransferenciaRepository.save(ctorigen);
        }
        public Transacciones boletadedeposito(Long id ){
            Transacciones transacciones = TransferenciaRepository.findById(id)
                    .orElseThrow(() -> new RuntimeException("transaccion no encontrada con id: " + id));


            return transacciones;
        }
    }


