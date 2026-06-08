package com.eco_vida.controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import com.eco_vida.model.Producto;
import com.eco_vida.model.repository.ProductoRepository;

@Controller
public class ProductoController {

    private final ProductoRepository repo;

    private final List<Producto> carrito = new ArrayList<>();

    public ProductoController(ProductoRepository repo) {
        this.repo = repo;
    }

    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("producto", new Producto());
        model.addAttribute("productos", repo.findAll());
        model.addAttribute("carrito", carrito);
        return "index";
    }

    @PostMapping("/guardar")
    public String guardar(@ModelAttribute Producto producto) {
        repo.save(producto);
        return "redirect:/";
    }

    @GetMapping("/agregar/{id}")
    public String agregar(@PathVariable Long id) {
        repo.findById(id).ifPresent(carrito::add);
        return "redirect:/";
    }

    @GetMapping("/limpiar")
    public String limpiar() {
        carrito.clear();
        return "redirect:/";
    }
}