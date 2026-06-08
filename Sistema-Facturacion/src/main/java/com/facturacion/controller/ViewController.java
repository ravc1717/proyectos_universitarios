package com.facturacion.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

import com.facturacion.model.Cliente;
import com.facturacion.model.ClienteRepository;

@Controller
public class ViewController {

    @Autowired
    private ClienteRepository clienteRepository;

    // Página principal
    @GetMapping("/")
    public String index() {
        return "index";
    }

    // Página de factura
    @GetMapping("/factura")
    public String factura() {
        return "factura";
    }

    // Otra página
    @GetMapping("/web")
    public String web() {
        return "web";
    }

    // Lista de clientes
    @GetMapping("/Clientes")
    public String clientes(Model model) {

        model.addAttribute("clientes", clienteRepository.findAll());

        return "Clientes";
    }

    // Abrir formulario para nuevo cliente
    @GetMapping("/clientes/nuevo")
    public String nuevoCliente(Model model) {

        model.addAttribute("cliente", new Cliente());

        return "Cliente_form";
    }

    // Guardar cliente
    @PostMapping("/clientes/guardar")
    public String guardarCliente(Cliente cliente) {

        clienteRepository.save(cliente);

        return "redirect:/Clientes";
    }

}