package com.example.servicio.repositories;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

import com.example.servicio.entities.SalaCine;

public interface SalaCineRepository extends JpaRepository<SalaCine, Long> {
    Optional<SalaCine> findByNombreAndEstado(String nombre, Boolean estado);
}
