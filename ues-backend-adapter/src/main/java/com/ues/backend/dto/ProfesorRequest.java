package com.ues.backend.dto;

public record ProfesorRequest(
        String nombre,
        String correo,
        String especialidad
) {
}