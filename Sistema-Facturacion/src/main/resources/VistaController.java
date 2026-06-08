package com.facturacion.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.facturacion.model.Factura;
import com.facturacion.model.Cliente;
import com.facturacion.model.Vendedor;
import com.facturacion.model.Arancel;
import com.facturacion.model.DetalleFactura;

import java.util.Arrays;

@Controller
public class VistaController {

    @GetMapping("/factura")
    public String mostrarFactura(Model model) {

        // Datos de ejemplo (más adelante puedes traerlos de la base de datos)
        Cliente cliente = new Cliente();
        cliente.setNombre("Juan Pérez");

        Vendedor vendedor = new Vendedor();
        vendedor.setNombre("Ana López");

        Arancel arancel1 = new Arancel();
        arancel1.setDescripcion("Servicio A");
        arancel1.setPrecio(100.0);

        Arancel arancel2 = new Arancel();
        arancel2.setDescripcion("Servicio B");
        arancel2.setPrecio(50.0);

        DetalleFactura detalle1 = new DetalleFactura();
        detalle1.setArancel(arancel1);
        detalle1.setCantidad(2);

        DetalleFactura detalle2 = new DetalleFactura();
        detalle2.setArancel(arancel2);
        detalle2.setCantidad(1);

        Factura factura = new Factura();
        factura.setCliente(cliente);
        factura.setVendedor(vendedor);
        factura.setDetalles(Arrays.asList(detalle1, detalle2));

        model.addAttribute("factura", factura);

        return "factura"; // apunta a factura.html en /src/main/resources/templates/
    }
}