package com.upana.academica.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Builder
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Carrera {
    private int idCarrera;
    private String codigoCarrera;
    private String nombreCarrera;
    private String facultad;
}
