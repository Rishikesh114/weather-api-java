package com.example.demo;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

@Service
public class WeatherService {

    // ⚠️ PASTE YOUR API KEY HERE
    private final String apiKey = "Your API key here"; 
    
    private final String apiUrl = "https://api.openweathermap.org/data/2.5/weather?q={city}&appid={key}&units=metric";

    public WeatherData getWeatherForCity(String city) {
        try {
            RestTemplate restTemplate = new RestTemplate();
            ObjectMapper mapper = new ObjectMapper();

            String finalUrl = apiUrl.replace("{city}", city).replace("{key}", apiKey);
            String jsonResponse = restTemplate.getForObject(finalUrl, String.class);
            JsonNode root = mapper.readTree(jsonResponse);
            
            String description = root.path("weather").get(0).path("description").asText();
            double temperature = root.path("main").path("temp").asDouble();

            // --- CLOTHING LOGIC STARTS HERE ---
            String recommendation;
            if (temperature < 15) {
                recommendation = "It's chilly! Wear a jacket. 🧥";
            } else if (temperature > 30) {
                recommendation = "It's hot! Stay cool and drink water. 🥤";
            } else if (description.contains("rain")) {
                recommendation = "Don't forget your umbrella! ☔";
            } else {
                recommendation = "Enjoy the nice weather! 👕";
            }

            return new WeatherData(city, description, temperature, recommendation);

        } catch (Exception e) {
            return new WeatherData(city, "Error", 0.0, "");
        }
    }
}