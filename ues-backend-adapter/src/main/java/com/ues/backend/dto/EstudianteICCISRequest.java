package com.ues.backend.dto;

public record EstudianteICCISRequest(
        Long codigo,
        String nombreCompleto,
        String email,
        String paisOrigen
) {
}