package com.example.servicio.repositories;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.example.servicio.entities.PeliculasSalaCine;

public interface PeliculasSalaCineRepository extends JpaRepository<PeliculasSalaCine, Long> {
    
    @Query("""
        SELECT psc
        FROM PeliculasSalaCine psc
        JOIN psc.pelicula p
        JOIN psc.sala s
        WHERE LOWER(p.nombre) = LOWER(:nombrePelicula)
          AND s.id = :idSala
          AND p.activo = true
    """)
    List<PeliculasSalaCine> buscarPorNombrePeliculaYSala(
            @Param("nombrePelicula") String nombrePelicula,
            @Param("idSala") Long idSala);
    
    @Query(value = "SELECT contar_peliculas_por_fecha(:fecha)",
           nativeQuery = true)
    Integer contarPeliculasPorFecha(
            @Param("fecha") LocalDate fecha);

    @Query("""
        SELECT psc
        FROM PeliculasSalaCine psc
        JOIN psc.sala s
        JOIN psc.pelicula p
        WHERE LOWER(s.nombre) = LOWER(:nombreSala)
          AND p.activo = true
    """)
    List<PeliculasSalaCine> buscarPeliculasPorNombreSala(
            @Param("nombreSala") String nombreSala);
}
