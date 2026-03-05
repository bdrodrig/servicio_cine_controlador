package com.example.servicio.controllers;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.servicio.entities.SalaCine;
import com.example.servicio.services.SalaCineService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;


@RestController
@RequiredArgsConstructor
@RequestMapping("/api/sala-cine")
@CrossOrigin(origins = "http://localhost:4200")

public class SalaCineController {
    
    private final SalaCineService salaCineService;

    @PostMapping("/crear")
    public ResponseEntity<SalaCine> crear(
            @Valid @RequestBody SalaCine salaCine) {
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(salaCineService.crear(salaCine));
    }

    @GetMapping("/listar")
    public ResponseEntity<List<SalaCine>> listar() {
        return ResponseEntity.ok(salaCineService.listar());
    }

    @DeleteMapping("/eliminar/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        salaCineService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
