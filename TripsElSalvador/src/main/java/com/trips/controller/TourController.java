package com.trips.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class TourController {

    @GetMapping("/")
    public String inicio() {
        return "index";
    }

    @GetMapping("/flores")
    public String flores() {
        return "flores";
    }

    @GetMapping("/suchitoto")
    public String suchitoto() {
        return "suchitoto";
    }

    @GetMapping("/boqueron")
    public String boqueron() {
        return "boqueron";
    }

    @GetMapping("/tunco")
    public String tunco() {
        return "tunco";
    }

}
