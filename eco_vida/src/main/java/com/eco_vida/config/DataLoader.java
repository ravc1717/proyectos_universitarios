package com.eco_vida.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.eco_vida.model.Producto;
import com.eco_vida.model.repository.ProductoRepository;

@Configuration
public class DataLoader {

    @Bean
    public CommandLineRunner init(ProductoRepository repo) {
        return args -> {

            // ⚠️ Evita duplicados cada vez que reinicias
            if (repo.count() > 0) {
                return;
            }

            repo.save(new Producto(
                    null,
                    "Botella Reutilizable",
                    "Acero inoxidable ecológico",
                    12.99,
                    50,
                    "https://images.unsplash.com/photo-1526401485004-2aa7b07f3c40?auto=format&fit=crop&w=600&q=80"
            ));

            repo.save(new Producto(
                    null,
                    "Bolsa Ecológica",
                    "Algodón orgánico reutilizable",
                    5.50,
                    100,
                    "https://images.unsplash.com/photo-1583947215259-38e31be8751f?auto=format&fit=crop&w=600&q=80"
            ));

            repo.save(new Producto(
                    null,
                    "Panel Solar Portátil",
                    "Carga solar para dispositivos",
                    45.00,
                    20,
                    "https://images.unsplash.com/photo-1509391366360-2e959784a276?auto=format&fit=crop&w=600&q=80"
            ));

            repo.save(new Producto(
                    null,
                    "Bombillo LED",
                    "Bajo consumo de energía",
                    3.25,
                    200,
                    "https://images.unsplash.com/photo-1565849904461-04a58ad377e0?auto=format&fit=crop&w=600&q=80"
            ));

            System.out.println("✅ Productos iniciales cargados correctamente");
        };
    }
}