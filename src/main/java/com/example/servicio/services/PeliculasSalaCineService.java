package com.example.servicio.services;

import java.time.LocalDate;
import java.util.List;

import com.example.servicio.entities.PeliculasSalaCine;

public interface PeliculasSalaCineService {
    
    List<PeliculasSalaCine> buscarPorNombreYSala(String nombrePelicula, Long idSala);
    
    Integer contarPeliculasPorFecha(LocalDate fecha);
    
    List<PeliculasSalaCine> buscarPeliculasPorNombreSala(String nombreSala);

    List<PeliculasSalaCine> listar();

    void asignarPeliculaASala(Long idPelicula, Long idSala, LocalDate fechaPublicacion, LocalDate fechaFin);
}
