package com.ues.backend.dto;

public record EstudianteResponse(
        Long id,
        String nombre,
        String correo,
        String pais
) {
}