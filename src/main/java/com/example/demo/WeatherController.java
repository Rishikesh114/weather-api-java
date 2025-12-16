package com.example.demo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class WeatherController {

    private final WeatherService weatherService;

    // Constructor Injection
    public WeatherController(WeatherService weatherService) {
        this.weatherService = weatherService;
    }

    // Endpoint: http://localhost:8080/weather?city=London
    @GetMapping("/weather")
    public WeatherData getWeather(@RequestParam(value = "city", defaultValue = "London") String city) {
        return weatherService.getWeatherForCity(city);
    }
}
