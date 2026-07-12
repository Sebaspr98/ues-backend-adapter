package com.ues.backend.dto;

public record EstudianteRequest(
        String nombre,
        String correo,
        String pais
) {
}