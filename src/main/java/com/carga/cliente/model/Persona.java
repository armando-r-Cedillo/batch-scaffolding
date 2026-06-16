package com.carga.cliente.model;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class Persona {

    private Long id;
    private String nombre;
    private String apellido;
    private Integer edad;
}
