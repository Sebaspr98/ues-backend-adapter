package com.ues.backend.controller;

import com.ues.backend.dto.EstudianteRequest;
import com.ues.backend.dto.EstudianteResponse;
import com.ues.backend.model.Estudiante;
import com.ues.backend.service.EstudianteService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.ues.backend.dto.EstudianteICCISRequest;

import java.util.List;

@RestController
@RequestMapping("/estudiantes")
public class EstudianteController {

    private final EstudianteService estudianteService;

    public EstudianteController(EstudianteService estudianteService) {
        this.estudianteService = estudianteService;
    }

    @GetMapping
    public ResponseEntity<List<EstudianteResponse>> listarEstudiantes() {
        return ResponseEntity.ok(estudianteService.listarEstudiantes());
    }

    @PostMapping
    public ResponseEntity<EstudianteResponse> crearEstudiante(@RequestBody EstudianteRequest request) {

        EstudianteResponse response = estudianteService.crearEstudiante(request);

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
    
    @PostMapping("/iccis")
    public ResponseEntity<EstudianteResponse> crearDesdeICCIS(
            @RequestBody EstudianteICCISRequest request) {

        EstudianteResponse response =
                estudianteService.crearEstudianteDesdeICCIS(request);

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

}