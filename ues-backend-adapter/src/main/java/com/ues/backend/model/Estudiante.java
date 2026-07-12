package com.ues.backend.model;

public class Estudiante {

    private Long id;
    private String nombre;
    private String correo;
    private String pais;

    public Estudiante() {
    }

    public Estudiante(Long id, String nombre, String correo, String pais) {
        this.id = id;
        this.nombre = nombre;
        this.correo = correo;
        this.pais = pais;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public String getPais() {
        return pais;
    }

    public void setPais(String pais) {
        this.pais = pais;
    }
}