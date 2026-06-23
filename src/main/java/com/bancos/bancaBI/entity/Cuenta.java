package com.bancos.bancaBI.entity;

import com.bancos.bancaBI.enums.estadoCuenta;
import com.bancos.bancaBI.enums.tipoCuenta;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import jakarta.validation.constraints.*;

import java.lang.ref.Reference;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table (name = "cuentas_bi")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Cuenta {
    @Id
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "El numero de cuenta es obligatorio")
    @Size(min = 7,max = 13,message = "El numero de cuenta debe tener entre 7 a 10 caracteres")
    @Column (name = "numeroCuenta",length = 13,unique = true)
    private String numeroCuenta;

    @NotNull(message = "El saldo no puede ser nulo")
    @DecimalMin(value = "0.0",message = "El saldo no puede ser negativo")
    @Column (name = "Saldo",nullable = false)
    private BigDecimal saldo;

    @Enumerated(EnumType.STRING)
    private estadoCuenta estado_cuenta;

    @Enumerated(EnumType.STRING)
    private tipoCuenta tipo_Cuenta;
    @ManyToOne (fetch = FetchType.EAGER)
    @JoinColumn(name = "cliente_dpi",referencedColumnName = "dpi_cliente",nullable = false)
    private Cliente cliente;
    @OneToMany(mappedBy = "cuenta",cascade = CascadeType.ALL)
    @JsonIgnore
    private List<Transacciones>transacciones = new ArrayList<>();






}
