package com.example.servicio.controllers;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.servicio.entities.Peliculas;
import com.example.servicio.services.PeliculasService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;


@RestController
@RequiredArgsConstructor
@RequestMapping("/api/peliculas")
@CrossOrigin(origins = "http://localhost:4200")

public class PeliculasController {

    private final PeliculasService peliculasService;

    @PostMapping("/crear")
    public ResponseEntity<Peliculas> crear(
            @Valid @RequestBody Peliculas pelicula) {
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(peliculasService.crear(pelicula));
    }

    @GetMapping("/listar")
    public ResponseEntity<List<Peliculas>> listar() {
        return ResponseEntity.ok(peliculasService.listar());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Peliculas> obtener(@PathVariable Long id) {
        return ResponseEntity.ok(peliculasService.obtenerPorId(id));
    }

    @PutMapping("/actualizar/{id}")
    public ResponseEntity<Peliculas> actualizar(
            @PathVariable Long id, 
            @Valid @RequestBody Peliculas peliculas) {
        return ResponseEntity.ok(
                peliculasService.actualizar(id, peliculas));
    }

    @DeleteMapping("/eliminar/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        peliculasService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}