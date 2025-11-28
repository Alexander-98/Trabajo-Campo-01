package com.upn.automovilregistro.service;

import com.upn.automovilregistro.model.Automovil;
import com.upn.automovilregistro.repository.AutomovilRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AutomovilServiceImpl implements AutomovilService {

    private final AutomovilRepository automovilRepository;

    @Override
    public List<Automovil> listarAutomoviles() {
        return automovilRepository.findAll();
    }

    @Override
    public void guardarAutomovil(Automovil automovil) {
        automovilRepository.save(automovil);
    }

    @Override
    public Automovil obtenerAutomovilPorId(Integer id) {
        return automovilRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Automovil no encontrado con id: " + id));
    }

    @Override
    public void eliminarAutomovil(Integer id) {
        automovilRepository.deleteById(id);
    }
}
