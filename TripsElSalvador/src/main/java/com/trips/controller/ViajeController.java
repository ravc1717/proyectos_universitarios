package com.trips. controller;

import com.trips.model.Viaje;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/viajes")
public class ViajeController {

    private List<Viaje> lista = new ArrayList<>();

    // LISTAR TODOS
    @GetMapping
    public List<Viaje> listar() {
        return lista;
    }

    // AGREGAR VIAJE
    @PostMapping
    public String agregar(@RequestBody Viaje viaje) {
        lista.add(viaje);
        return "Viaje agregado correctamente";
    }
}