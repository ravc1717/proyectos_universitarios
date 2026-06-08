package com.DemoJPA.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.DemoJPA.model.Categoria;
import com.DemoJPA.repository.CategoriaRepository;

@RestController
@RequestMapping("/categoria")
public class CategoriaController {

    @Autowired
    private CategoriaRepository repo;

    @PostMapping
    public Categoria guardar(@RequestBody Categoria categoria) {
        return repo.save(categoria);
    }

    @GetMapping
    public List<Categoria> listar() {
        return repo.findAll();
    }
}
