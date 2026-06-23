package com.bancos.bancaBI.entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import com.bancos.bancaBI.enums.EstadoRemesa;

import jakarta.annotation.Generated;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "cobro_remesa")
@AllArgsConstructor
@Data
@NoArgsConstructor
public class CobroRemesa {
    @Id
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    private long id;

    @NotBlank (message = "El numero de la remesa es obligatorio")
    @Size (min = 10, max = 12, message = "El numero de la remesa debe tener entre 10 y 12 caracteres")
    @Column (name ="numero_remesa",length = 12, nullable = false,unique = true)
    private String numeroRemesa;

    
    @NotBlank (message = "El nombre del remitente es obligatorio")
    @Size (min = 3, max = 80, message = "El nombre del remitente debe tener entre 3 a 80 caracteres")
    @Column(name = "nombre_remitente",length = 80, nullable = false)
    private String nombreRemitente;

    @NotNull (message= "El monto de la remesa no puede ser nulo")
    @DecimalMin (value = "0.0",message = "El monto de la remesa no puede ser negativo")
    @Column (name = "monto_remesa",nullable = false)
    private BigDecimal montoRemesa;
    
    @Enumerated(EnumType.STRING)
    @Column (name = "estado_remesa",nullable = false)
    private EstadoRemesa estadoRemesa;

    @Column (name = "fecha_cobro",nullable = false)
    private LocalDateTime fechaCobro;





    

}
