package com.eco_vida.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.eco_vida.model.Evento;
import com.eco_vida.model.repository.EventoRepository;

@Controller
@RequestMapping("/eventos")
public class EventoController {

    private final EventoRepository repo;

    public EventoController(EventoRepository repo) {
        this.repo = repo;
    }

    // 📄 Mostrar formulario + lista
    @GetMapping
    public String verPagina(Model model) {
        model.addAttribute("evento", new Evento());
        model.addAttribute("eventos", repo.findAll());
        return "eventos";
    }

    // 💾 Guardar evento
    @PostMapping("/guardar")
    public String guardar(@ModelAttribute Evento evento) {
        repo.save(evento);
        return "redirect:/eventos";
    }

    // ❌ Eliminar evento
    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable Long id) {
        repo.deleteById(id);
        return "redirect:/eventos";
    }
}