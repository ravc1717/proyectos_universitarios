package com.iot.dashoard.service;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.Map;

@Service
public class WeatherService {

    private final String URL =
        "https://api.open-meteo.com/v1/forecast?latitude=13.6929&longitude=-89.2182&current=temperature_2m,relative_humidity_2m";

    public Map getWeather() {
        RestTemplate rest = new RestTemplate();
        return rest.getForObject(URL, Map.class);
    }
}
