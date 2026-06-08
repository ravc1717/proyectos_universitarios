package com.iot.dashoard.controller;

import com.iot.dashoard.model.SensorData;
import com.iot.dashoard.repository.SensorRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;

@Controller
@RequestMapping("/sensores")
public class SensorController {

    @Autowired
    private SensorRepository repo;

    // ✅ ABRE FORMULARIO
    @GetMapping("/form")
    public String form(Model model) {
        model.addAttribute("sensor", new SensorData());
        return "form-sensor";
    }

    // ✅ GUARDA DATOS
    @PostMapping("/guardar")
    public String guardar(@ModelAttribute SensorData sensor) {

        sensor.setFecha(LocalDateTime.now()); // seguridad extra
        repo.save(sensor);

        return "redirect:/sensores/form";
    }

    // ✅ HISTORIAL
    @GetMapping("/lista")
    public String lista(Model model) {
        model.addAttribute("datos", repo.findAll());
        return "lista-sensores";
    }
}