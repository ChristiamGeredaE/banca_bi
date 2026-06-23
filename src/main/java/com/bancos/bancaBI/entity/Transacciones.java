    package com.bancos.bancaBI.entity;

    import com.bancos.bancaBI.enums.tipo;
    import com.fasterxml.jackson.annotation.JsonBackReference;
    import com.fasterxml.jackson.annotation.JsonManagedReference;
    import jakarta.persistence.*;
    import lombok.AllArgsConstructor;
    import lombok.Data;
    import lombok.NoArgsConstructor;
    import jakarta.validation.constraints.*;

    import java.math.BigDecimal;

    @Entity
    @Table  (name ="transacciones")
    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public class Transacciones {
        //id autoincrementable para la tabla de transacciones
        @Id
        @GeneratedValue (strategy = GenerationType.IDENTITY)
        private Long id;

        //atributos para la tabla
        //iniciamos con tipo (Nos servira para llamar a los Enums tipo)

        @Enumerated (EnumType.STRING)
        private tipo tipos;

        @NotNull(message = "El monto no puede ser nulo")
        @DecimalMin(value = "0.0",message = "El monto no puede ser negativo")
        @Column (name = "monto", nullable = false)
        private BigDecimal monto;

        @Column (name = "fechaTransaccion",nullable = false,length = 30)
        private String fecha;


        @Column (name = "mensaje",nullable = false,length = 233)
        private String mensaje;
        public Transacciones (String tipo,double monto,String fecha, String mensaje){

        }

        @ManyToOne (fetch = FetchType.EAGER)
        @JoinColumn (name = "numero_cuenta",referencedColumnName = "numeroCuenta" )
        @JsonBackReference
        private Cuenta cuenta;



    }
