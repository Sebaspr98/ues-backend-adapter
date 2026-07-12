package com.ues.backend.builder;

import com.ues.backend.model.Estudiante;

public class EstudianteBuilder {

    private Long id;
    private String nombre;
    private String correo;
    private String pais;

    public EstudianteBuilder id(Long id) {
        this.id = id;
        return this;
    }

    public EstudianteBuilder nombre(String nombre) {
        this.nombre = nombre;
        return this;
    }

    public EstudianteBuilder correo(String correo) {
        this.correo = correo;
        return this;
    }

    public EstudianteBuilder pais(String pais) {
        this.pais = pais;
        return this;
    }

    public Estudiante build() {
        return new Estudiante(id, nombre, correo, pais);
    }
}