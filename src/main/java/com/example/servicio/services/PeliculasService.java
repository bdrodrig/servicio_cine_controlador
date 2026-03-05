package com.example.servicio.services;

import java.util.List;

import com.example.servicio.entities.Peliculas;


public interface PeliculasService {

    Peliculas crear(Peliculas pelicula);

    List<Peliculas> listar();

    Peliculas obtenerPorId(Long id);

    Peliculas actualizar(Long id, Peliculas pelicula);

    void eliminar(Long id);
    
}