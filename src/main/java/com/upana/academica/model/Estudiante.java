package com.upana.academica.model;

import lombok.*;

import java.time.LocalDate;

@NoArgsConstructor
@Getter
@Setter
public class Estudiante {

    private int idEstudiante;
    private String carne;
    private String primerNombre;
    private String apellido;
    private String email;
    private String telefono; // nullable
    private LocalDate fechaInscripcion;
    private int idCarrera;

    public Estudiante(String carne, String primerNombre, String apellido,
                      String email, String telefono,
                      LocalDate fechaInscripcion, int idCarrera) {
        this.carne = carne;
        this.primerNombre = primerNombre;
        this.apellido = apellido;
        this.email = email;
        this.telefono = telefono;
        this.fechaInscripcion = fechaInscripcion;
        this.idCarrera = idCarrera;
    }

    @Override
    public String toString() {
        return String.format("[%d] %s %s | Carné: %s | Email: %s",
                idEstudiante, primerNombre, apellido, carne, email);
    }

}
