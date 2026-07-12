package com.ues.backend.service;

import com.ues.backend.builder.EstudianteBuilder;
import com.ues.backend.dto.EstudianteRequest;
import com.ues.backend.dto.EstudianteResponse;
import com.ues.backend.model.Estudiante;
import org.springframework.stereotype.Service;
import adapter.EstudianteAdapter;
import com.ues.backend.dto.EstudianteICCISRequest;
import external.EstudianteICCIS;

import java.util.ArrayList;
import java.util.List;

@Service
public class EstudianteService {

    private final List<Estudiante> estudiantes = new ArrayList<>();
    private Long contadorId = 1L;

    public List<EstudianteResponse> listarEstudiantes() {

    List<EstudianteResponse> respuesta = new ArrayList<>();

    for (Estudiante estudiante : estudiantes) {

        respuesta.add(new EstudianteResponse(
                estudiante.getId(),
                estudiante.getNombre(),
                estudiante.getCorreo(),
                estudiante.getPais()
        ));

    }

    return respuesta;
}

    public EstudianteResponse crearEstudiante(EstudianteRequest request) {

        Estudiante estudiante = new EstudianteBuilder()
                .id(contadorId++)
                .nombre(request.nombre())
                .correo(request.correo())
                .pais(request.pais())
                .build();

        estudiantes.add(estudiante);

        return new EstudianteResponse(
                estudiante.getId(),
                estudiante.getNombre(),
                estudiante.getCorreo(),
                estudiante.getPais()
        );
    }
    public EstudianteResponse crearEstudianteDesdeICCIS(EstudianteICCISRequest request) {

        EstudianteICCIS estudianteICCIS = new EstudianteICCIS(
                request.codigo(),
                request.nombreCompleto(),
                request.email(),
                request.paisOrigen()
        );

        EstudianteAdapter adapter = new EstudianteAdapter();

        Estudiante estudiante = adapter.convertir(estudianteICCIS);

        estudiantes.add(estudiante);

        return new EstudianteResponse(
                estudiante.getId(),
                estudiante.getNombre(),
                estudiante.getCorreo(),
                estudiante.getPais()
        );
    }

}