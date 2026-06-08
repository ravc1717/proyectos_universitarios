package com.tecnova.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    // 🔹 Página principal
    @GetMapping("/")
    public String inicio() {
        return "index";
    }

    // 🔹 Servicios
    @GetMapping("/servicios")
    public String servicios() {
        return "servicios";
    }

    // 🔹 Nosotros
    @GetMapping("/nosotros")
    public String nosotros() {
        return "nosotros";
    }

    // 🔹 Contacto
    @GetMapping("/contacto")
    public String contacto() {
        return "contacto";
    }

    // 🔥 NUEVO: ORGANIGRAMA 3D
    @GetMapping("/organigrama")
    public String organigrama() {
        return "organigrama";
    }
}