package com.ues.backend.controller;

import com.ues.backend.dto.FacultadRequest;
import com.ues.backend.dto.FacultadResponse;
import com.ues.backend.service.FacultadService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/facultades")
public class FacultadController {

    private final FacultadService facultadService;

    public FacultadController(FacultadService facultadService) {
        this.facultadService = facultadService;
    }

    @GetMapping
    public ResponseEntity<List<FacultadResponse>> listarFacultades() {
        return ResponseEntity.ok(facultadService.listarFacultades());
    }

    @PostMapping
    public ResponseEntity<FacultadResponse> crearFacultad(@RequestBody FacultadRequest request) {

        FacultadResponse response = facultadService.crearFacultad(request);

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

}