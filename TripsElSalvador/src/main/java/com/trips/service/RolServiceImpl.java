package com.trips.service;

import java.time.LocalDate;
import java.util.List;

import org.springframework.stereotype.Service;

import com.trips.model.Rol;
import com.trips.repository.RolRepository;

@Service
public class RolServiceImpl implements IRolService {

    private final RolRepository rolRepository;

    public RolServiceImpl(RolRepository rolRepository) {
        this.rolRepository = rolRepository;
    }

    @Override
    public List<Rol> listarRoles() {

        // 🔥 Si está vacío, crea datos automáticos
        if (rolRepository.count() == 0) {

            rolRepository.save(new Rol("Vendedor", "Encargado de ventas", true, LocalDate.now()));
            rolRepository.save(new Rol("Administrador", "Control total del sistema", true, LocalDate.now()));
            rolRepository.save(new Rol("Visitante", "Solo puede ver información", false, LocalDate.now()));
            rolRepository.save(new Rol("Gerente", "Supervisa operaciones", true, LocalDate.now()));
            rolRepository.save(new Rol("Cliente", "Usuario externo del sistema", true, LocalDate.now()));
        }

        return rolRepository.findAll();
    }

    @Override
    public Rol buscarPorId(Long id) {
        return rolRepository.findById(id).orElse(null);
    }
}