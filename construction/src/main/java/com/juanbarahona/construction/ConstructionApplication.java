package com.juanbarahona.construction;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.jdbc.autoconfigure.DataSourceAutoConfiguration;

@SpringBootApplication(exclude = {DataSourceAutoConfiguration.class})
public class ConstructionApplication {

    public static void main(String[] args) {
        SpringApplication.run(ConstructionApplication.class, args);
        System.out.println("🚀 Aplicación corriendo en http://localhost:8060/");
    }
}