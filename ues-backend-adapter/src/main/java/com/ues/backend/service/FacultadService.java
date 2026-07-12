package com.ues.backend.service;

import com.ues.backend.dto.FacultadRequest;
import com.ues.backend.dto.FacultadResponse;
import com.ues.backend.model.Facultad;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class FacultadService {

    private final List<Facultad> facultades = new ArrayList<>();
    private Long contadorId = 1L;

    public List<FacultadResponse> listarFacultades() {

        List<FacultadResponse> respuesta = new ArrayList<>();

        for (Facultad facultad : facultades) {
            respuesta.add(new FacultadResponse(
                    facultad.getId(),
                    facultad.getNombre()
            ));
        }

        return respuesta;
    }

    public FacultadResponse crearFacultad(FacultadRequest request) {

        Facultad facultad = new Facultad(
                contadorId++,
                request.nombre()
        );

        facultades.add(facultad);

        return new FacultadResponse(
                facultad.getId(),
                facultad.getNombre()
        );
    }

}