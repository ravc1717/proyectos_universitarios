package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.modelo.Alumno;
import com.example.demo.repository.AlumnoRepository;

@RestController
public class AlumnoController {

    @Autowired
    private AlumnoRepository alumnoRepository;

    @GetMapping("/insertar")
    public String insertarAlumno() {

        Alumno alumno = new Alumno();
        alumno.setCarnet("UFG002");
        alumno.setNombre("Rodrigo");
        alumno.setCarrera("Ingenieria en Sistemas");
        alumno.setEdad(21);

        alumnoRepository.save(alumno);

        return "Alumno insertado correctamente en SQL Server";
    }
}

    