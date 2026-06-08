package com.eco_vida.service;

import com.eco_vida.model.ItemCarrito;
import com.eco_vida.model.Producto;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class CarritoService {

    private List<ItemCarrito> items = new ArrayList<>();

    public void agregar(Producto p) {

        for (ItemCarrito i : items) {
            if (i.getProducto().getId().equals(p.getId())) {
                i.setCantidad(i.getCantidad() + 1);
                return;
            }
        }

        ItemCarrito item = new ItemCarrito();
        item.setProducto(p);
        item.setCantidad(1);

        items.add(item);
    }

    public List<ItemCarrito> getItems() {
        return items;
    }

    public double total() {
        return items.stream()
                .mapToDouble(ItemCarrito::getTotal)
                .sum();
    }

    public void limpiar() {
        items.clear();
    }
}