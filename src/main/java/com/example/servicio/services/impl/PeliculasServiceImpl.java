package com.example.servicio.services.impl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.servicio.entities.Peliculas;
import com.example.servicio.exceptions.ResourceNotFoundException;
import com.example.servicio.repositories.PeliculasRepository;
import com.example.servicio.services.PeliculasService;

import lombok.RequiredArgsConstructor;



@Service
@RequiredArgsConstructor
public class PeliculasServiceImpl implements PeliculasService {

    private final PeliculasRepository peliculasRepository;
    
    @Override
    public Peliculas crear(Peliculas pelicula) {
        pelicula.setId(null);
        pelicula.setActivo(true);
        return peliculasRepository.save(pelicula);
    }

    @Override
    public List<Peliculas> listar() {
        return peliculasRepository.findAll();
    }

    @Override
    public Peliculas obtenerPorId(Long id) {
        return peliculasRepository.findById(id)
                                    // .filter(Peliculas::getActivo)
                                        .orElseThrow(() -> new ResourceNotFoundException("Película no encontrada con id: " + id));
    }

    @Override
    public Peliculas actualizar(Long id, Peliculas pelicula) {
        Peliculas peliculaExistente = obtenerPorId(id);
        peliculaExistente.setNombre(pelicula.getNombre());
        peliculaExistente.setDuracion(pelicula.getDuracion());
        peliculaExistente.setName(pelicula.getName());
        return peliculasRepository.save(peliculaExistente);
    }

    @Override
    public void eliminar(Long id) {

        if (!peliculasRepository.existsById(id)) {
            throw new ResourceNotFoundException("Película no encontrada con id: " + id);
        }
        peliculasRepository.deleteById(id);
    }
}
