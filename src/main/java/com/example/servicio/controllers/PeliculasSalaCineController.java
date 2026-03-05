package com.example.servicio.controllers;

import java.time.LocalDate;
import java.util.List;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.servicio.entities.PeliculasSalaCine;
import com.example.servicio.services.PeliculasSalaCineService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/peliculas-sala-cine")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:4200")

public class PeliculasSalaCineController {
    
    private final PeliculasSalaCineService peliculasSalaCineService;

   
    @GetMapping("/buscar")
    public ResponseEntity<?> buscarPorNombreYSala(@RequestParam String nombrePelicula, @RequestParam Long idSala) {
        return ResponseEntity.ok(peliculasSalaCineService.buscarPorNombreYSala(nombrePelicula, idSala));
    }

    @GetMapping("/listar")
    public ResponseEntity<List<PeliculasSalaCine>> listar() {
        return ResponseEntity.ok(peliculasSalaCineService.listar());
    }

    @GetMapping("/cantidad-por-fecha")
    public ResponseEntity<?> contarPorFecha(
            @RequestParam
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
            LocalDate fecha) {

        return ResponseEntity.ok(
                peliculasSalaCineService.contarPeliculasPorFecha(fecha));
    }

    // CONSULTA 3
    @GetMapping("/peliculas-por-sala")
    public ResponseEntity<?> buscarPorNombreSala(
            @RequestParam String nombreSala) {

        return ResponseEntity.ok(
                peliculasSalaCineService.buscarPeliculasPorNombreSala(nombreSala));
    }

    @PostMapping
    public ResponseEntity<Void> asignarPeliculaASala(
            @RequestParam Long idPelicula,
            @RequestParam Long idSala,
            @RequestParam LocalDate fechaPublicacion,
            @RequestParam LocalDate fechaFin
        ) {
        peliculasSalaCineService.asignarPeliculaASala(idPelicula, idSala, fechaPublicacion, fechaFin);
        return ResponseEntity.ok().build();
    }
}


    