package com.ues.backend.service;

import com.ues.backend.dto.ProfesorRequest;
import com.ues.backend.dto.ProfesorResponse;
import com.ues.backend.model.Profesor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ProfesorService {

    private final List<Profesor> profesores = new ArrayList<>();
    private Long contadorId = 1L;

    public List<ProfesorResponse> listarProfesores() {

        List<ProfesorResponse> respuesta = new ArrayList<>();

        for (Profesor profesor : profesores) {
            respuesta.add(new ProfesorResponse(
                    profesor.getId(),
                    profesor.getNombre(),
                    profesor.getCorreo(),
                    profesor.getEspecialidad()
            ));
        }

        return respuesta;
    }

    public ProfesorResponse crearProfesor(ProfesorRequest request) {

        Profesor profesor = new Profesor(
                contadorId++,
                request.nombre(),
                request.correo(),
                request.especialidad()
        );

        profesores.add(profesor);

        return new ProfesorResponse(
                profesor.getId(),
                profesor.getNombre(),
                profesor.getCorreo(),
                profesor.getEspecialidad()
        );
    }
}