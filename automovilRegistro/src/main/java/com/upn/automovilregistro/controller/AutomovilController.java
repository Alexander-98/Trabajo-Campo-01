package com.upn.automovilregistro.controller;

import com.upn.automovilregistro.model.Automovil;
import com.upn.automovilregistro.service.AutomovilService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
@RequiredArgsConstructor
public class AutomovilController {

    private final AutomovilService automovilService;

    @GetMapping("/automoviles")
    public String verPaginaInicio(Model model) {
        model.addAttribute("listarAutomoviles", automovilService.listarAutomoviles());
        return "automoviles/automoviles";
    }

    @GetMapping("nuevoAutomovil")
    public String nuevoAutomovil(Model model) {
        Automovil automovil = new Automovil();
        model.addAttribute("automovil", automovil);
        return "automoviles/nuevoAutomovil";
    }

    @PostMapping("/guardarAutomovil")
    public String guardarAutomovil(@ModelAttribute("automovil") Automovil automovil){
        automovilService.guardarAutomovil(automovil);
        return "redirect:/automoviles";
    }

    @GetMapping("/actualizarAutomovil/{id}")
    public String actualizarAutomovil(@PathVariable(value="id") Integer id, Model model){
        Automovil automovil = automovilService.obtenerAutomovilPorId(id);
        model.addAttribute("automovil", automovil);
        return "automoviles/actualizarAutomovil";
    }

    @GetMapping("/eliminarAutomovil/{id}")
    public String eliminarAutomovil(@PathVariable(value="id") Integer id){
        automovilService.eliminarAutomovil(id);
        return "redirect:/automoviles";
    }

}
