package com.ues.backend.controller;

import com.ues.backend.dto.ProfesorRequest;
import com.ues.backend.dto.ProfesorResponse;
import com.ues.backend.service.ProfesorService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/profesores")
public class ProfesorController {

    private final ProfesorService profesorService;

    public ProfesorController(ProfesorService profesorService) {
        this.profesorService = profesorService;
    }

    @GetMapping
    public ResponseEntity<List<ProfesorResponse>> listarProfesores() {
        return ResponseEntity.ok(profesorService.listarProfesores());
    }

    @PostMapping
    public ResponseEntity<ProfesorResponse> crearProfesor(@RequestBody ProfesorRequest request) {

        ProfesorResponse response = profesorService.crearProfesor(request);

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
}