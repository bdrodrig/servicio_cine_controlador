package com.example.servicio.services;
import java.util.List;

import com.example.servicio.entities.SalaCine;

public interface SalaCineService {
    SalaCine crear(SalaCine salaCine);

    List<SalaCine> listar();

    void eliminar(Long id);
}
