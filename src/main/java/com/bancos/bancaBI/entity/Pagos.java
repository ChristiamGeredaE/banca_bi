package com.bancos.bancaBI.entity;

import com.bancos.bancaBI.enums.estadoCuenta;
import com.bancos.bancaBI.enums.tiposPagos;
import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.*;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table (name = "pagos")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Pagos {
    @Id
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank (message = "La Referencia del servicio es obligatoria")
    @Size(min = 4,max = 20,message = "La referencia debe estar entre 7 a 20 caracteres")
    @Column (name ="Referencia_Servicio",nullable = false,length = 20)
    private String referenciaServi;

    @NotNull (message = "El monto no puede ser nulo")
    @DecimalMin(value = "0.0",message = "El monto no puede ser negativo")
    @Column (name = "montoService",nullable = false)
    private BigDecimal montoservi;

    @NotNull(message = "La fecha es obligatoria")
    @Column (name="fechaPago",nullable = false)
    private LocalDateTime fechaPago;
    
    @NotBlank(message = "Los datos del pago son obligatorios")
    @Column (name ="datos_pago",nullable = true)
    private String datosPago;

    @NotBlank(message = "El codigo debe ser obligatorio")
    @Column (name ="codigoAutorizacion",nullable = false,unique = true)
    private String codigoAut;
    @Enumerated(EnumType.STRING)
    private tiposPagos tipos_Pagos;
    @ManyToOne
    @JoinColumn(name = "numeroCuenta")
    @JsonIgnore
    private Cuenta cuenta;

}

