package com.example.servicio.services.impl;
import java.time.LocalDate;
import java.util.List;

import org.springframework.stereotype.Service;

import com.example.servicio.entities.Peliculas;
import com.example.servicio.entities.PeliculasSalaCine;
import com.example.servicio.entities.SalaCine;
import com.example.servicio.exceptions.ResourceNotFoundException;
import com.example.servicio.repositories.PeliculasRepository;
import com.example.servicio.repositories.PeliculasSalaCineRepository;
import com.example.servicio.repositories.SalaCineRepository;
import com.example.servicio.services.PeliculasSalaCineService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class PeliculasSalaCineServiceImpl implements PeliculasSalaCineService {
    private final PeliculasSalaCineRepository repository;
    private final PeliculasRepository peliculasRepository;
    private final SalaCineRepository salaCineRepository;
    

    @Override
    public List<PeliculasSalaCine> buscarPorNombreYSala(
            String nombrePelicula, Long idSala) {

        List<PeliculasSalaCine> resultado =
                repository.buscarPorNombrePeliculaYSala(
                        nombrePelicula, idSala);

        if (resultado.isEmpty()) {
            throw new ResourceNotFoundException(
                    "No se encontró la película en la sala indicada");
        }

        return resultado;
    }

    @Override
    public Integer contarPeliculasPorFecha(LocalDate fecha) {
        return repository.contarPeliculasPorFecha(fecha);
    }

    @Override
    public List<PeliculasSalaCine> buscarPeliculasPorNombreSala(String nombreSala) {
        List<PeliculasSalaCine> resultado =
                repository.buscarPeliculasPorNombreSala(nombreSala);

        if (resultado.isEmpty()) {
            throw new ResourceNotFoundException(
                    "No se encontraron películas para la sala indicada");
        }

        return resultado;
    }

    @Override
    public void asignarPeliculaASala(Long idPelicula, 
        Long idSala, 
        LocalDate fechaPublicacion, 
        LocalDate fechaFin) {

        Peliculas pelicula = peliculasRepository.findById(idPelicula)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Película no encontrada con ID: " + idPelicula));
        
        SalaCine sala = salaCineRepository.findById(idSala)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Sala de cine no encontrada con ID: " + idSala));

        PeliculasSalaCine peliculaSala = new PeliculasSalaCine();
        peliculaSala.setPelicula(pelicula);
        peliculaSala.setSala(sala);
        peliculaSala.setFechaPublicacion(fechaPublicacion);
        peliculaSala.setFechaFin(fechaFin);

        repository.save(peliculaSala);
    }

    @Override
    public List<PeliculasSalaCine> listar() {
        return repository.findAll();
    }
}
  