package com.iot.dashoard.controller;

import com.iot.dashoard.service.WeatherService;
import com.iot.dashoard.repository.SensorRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.Map;

@Controller
public class DashboardController {

    @Autowired
    private WeatherService weatherService;

    @Autowired
    private SensorRepository repo;

    @GetMapping("/")
    public String dashboard(Model model) {

        Map weather = weatherService.getWeather();

        Map current = (Map) weather.get("current");

        model.addAttribute("temp", current.get("temperature_2m"));
        model.addAttribute("hum", current.get("relative_humidity_2m"));

        return "dashboard";
    }
}