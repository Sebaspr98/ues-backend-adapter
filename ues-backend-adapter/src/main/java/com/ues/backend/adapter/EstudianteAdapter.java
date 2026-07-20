package com.ues.backend.adapter;

import com.ues.backend.external.EstudianteICCIS;
import com.ues.backend.model.Estudiante;

public class EstudianteAdapter {

    public Estudiante convertir(EstudianteICCIS estudianteICCIS) {

        Estudiante estudiante = new Estudiante();

        estudiante.setId(estudianteICCIS.getCodigo());
        estudiante.setNombre(estudianteICCIS.getNombreCompleto());
        estudiante.setCorreo(estudianteICCIS.getEmail());
        estudiante.setPais(estudianteICCIS.getPaisOrigen());

        return estudiante;
    }

}