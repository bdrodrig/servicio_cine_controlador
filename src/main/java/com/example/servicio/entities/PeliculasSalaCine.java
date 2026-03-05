package com.example.servicio.entities;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;


@Entity
@Table(name = "pelicula_sala_cine")
@Getter @Setter

public class PeliculasSalaCine {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_pelicula_sala")
    private Long id;

    @ManyToOne
    @JoinColumn(name = "id_pelicula")
    private Peliculas pelicula;

    @ManyToOne
    @JoinColumn(name = "id_sala_cine")
    private SalaCine sala;

    @Column(name = "fecha_publicacion")
    private LocalDate fechaPublicacion;

    @Column(name = "fecha_fin")
    private LocalDate fechaFin;
}
