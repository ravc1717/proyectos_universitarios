package com.trips.service;

import com.trips.model.Viaje;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class ViajeService {

    private final List<Viaje> lista = new ArrayList<>();

    // LISTAR TODOS
    public List<Viaje> listar() {
        return lista;
    }

    // GUARDAR
    public Viaje guardar(Viaje v) {
        lista.add(v);
        return v;
    }

    // BUSCAR POR ID
    public Viaje buscar(Long id) {
        Optional<Viaje> viaje = lista.stream()
                .filter(v -> v.getId().equals(id))
                .findFirst();

        return viaje.orElse(null);
    }

    // ELIMINAR
    public void eliminar(Long id) {
        lista.removeIf(v -> v.getId().equals(id));
    }
}