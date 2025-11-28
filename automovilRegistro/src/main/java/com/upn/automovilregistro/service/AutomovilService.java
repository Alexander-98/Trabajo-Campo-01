package com.upn.automovilregistro.service;

import com.upn.automovilregistro.model.Automovil;

import java.util.List;

public interface AutomovilService {
    List<Automovil> listarAutomoviles();
    void guardarAutomovil(Automovil automovil);
    Automovil obtenerAutomovilPorId(Integer id);
    void eliminarAutomovil(Integer id);
}
