package com.ues.backend.external;

public class EstudianteICCIS {

    private Long codigo;
    private String nombreCompleto;
    private String email;
    private String paisOrigen;

    public EstudianteICCIS() {
    }

    public EstudianteICCIS(Long codigo, String nombreCompleto, String email, String paisOrigen) {
        this.codigo = codigo;
        this.nombreCompleto = nombreCompleto;
        this.email = email;
        this.paisOrigen = paisOrigen;
    }

    public Long getCodigo() {
        return codigo;
    }

    public void setCodigo(Long codigo) {
        this.codigo = codigo;
    }

    public String getNombreCompleto() {
        return nombreCompleto;
    }

    public void setNombreCompleto(String nombreCompleto) {
        this.nombreCompleto = nombreCompleto;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPaisOrigen() {
        return paisOrigen;
    }

    public void setPaisOrigen(String paisOrigen) {
        this.paisOrigen = paisOrigen;
    }
}