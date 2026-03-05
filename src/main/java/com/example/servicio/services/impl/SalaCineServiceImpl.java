package com.example.servicio.services.impl;
import java.util.List;

import org.springframework.stereotype.Service;

import com.example.servicio.entities.SalaCine;
import com.example.servicio.repositories.SalaCineRepository;
import com.example.servicio.services.SalaCineService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class SalaCineServiceImpl implements SalaCineService {
    
    private final SalaCineRepository salaCineRepository;

    @Override
    public SalaCine crear(SalaCine salaCine) {
        salaCine.setId(null);
        return salaCineRepository.save(salaCine);
    }

    @Override
    public void eliminar(Long id) {
        if (!salaCineRepository.existsById(id)) {
            throw new RuntimeException("Sala de cine no encontrada con id: " + id);
        }
        salaCineRepository.deleteById(id);
    }

    @Override
    public List<SalaCine> listar() {
        return salaCineRepository.findAll();
    }
};
