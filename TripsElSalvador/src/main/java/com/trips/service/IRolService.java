package com.trips.service;

import java.util.List;
import com.trips.model.Rol;

public interface IRolService {

    List<Rol> listarRoles();

    Rol buscarPorId(Long id);
}