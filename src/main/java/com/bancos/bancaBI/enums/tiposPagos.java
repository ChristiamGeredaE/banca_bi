package com.bancos.bancaBI.enums;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Getter;


@AllArgsConstructor
@Getter

public enum tiposPagos {

    LUZ(List.of("Nis"), "Distribuidora Eléctrica"),

    AGUA(List.of ("No. Contador"), "Municipalidad"),

    TELEFONIA(List.of("No. Telefono"), "Operador Logístico"),

    INTERNET(List.of("No. Contrato"), "Proveedor de Red"),

    UNIVERSIDAD(List.of("carnet","Semestre","mes") , "Provedor Educativo") ;



    private final List<String> camposRequeridos;

    private final String entidadReceptora;
   

   
    





    }
