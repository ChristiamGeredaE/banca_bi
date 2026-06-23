package com.bancos.bancaBI.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import jakarta.validation.constraints.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table (name="clientes")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Cliente {
    @Id
    @NotBlank (message = "EL dpi es obligatorio")
    @Size(min = 13,max = 13,message = "Debe tener 13 digitos")
    @Column (name = "dpi_cliente",length = 13)
    private String dpiCliente;

    @NotBlank (message = "El nombre debe ser obligatorio")
    @Size(min = 3,max = 30,message = "El nombre debe tener entre 3 y 30 caracteres")
    @Column (name ="nombre_cliente",nullable = false,length = 30)
    private String nombre;

    @NotBlank (message = "El telefono es obligatorio")
    @Pattern(regexp = "^[0-9]{8}$",message = "El telefono debe tener 8 digitos")
    @Column (name ="telefono_cliente",length = 15)
    private String telefono;

    @Email (message = "El email no tiene un formato valido")
    @NotBlank(message = "El email es obligatorio")
    @Column (name ="email_cliente",length = 30)
    private String email;

        @NotBlank(message = "el password es obligatorio")
        @Column (name="contrasena_cliente",nullable = false)
        private String password;

    @Column (name="role")
    private String role ="ROLE_CLIENTE";


    @OneToMany (mappedBy = "cliente")
    @JsonIgnore
    private List<Cuenta> cuentas = new ArrayList<>();






}
