package com.ues.backend.dto;

public record ProfesorResponse(
        Long id,
        String nombre,
        String correo,
        String especialidad
) {
}