package com.example.servicio.repositories;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.servicio.entities.Peliculas;


public interface PeliculasRepository extends JpaRepository<Peliculas, Long> {
    Optional<Peliculas> findByNombreAndActivo(String nombre, Boolean activo);
}
 