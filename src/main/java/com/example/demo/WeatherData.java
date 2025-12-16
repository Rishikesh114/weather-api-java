package com.example.demo;

public class WeatherData {
    private String city;
    private String description;
    private double temperature;
    private String recommendation; // <--- New Field

    // Updated Constructor
    public WeatherData(String city, String description, double temperature, String recommendation) {
        this.city = city;
        this.description = description;
        this.temperature = temperature;
        this.recommendation = recommendation;
    }

    // Getters
    public String getCity() { return city; }
    public String getDescription() { return description; }
    public double getTemperature() { return temperature; }
    public String getRecommendation() { return recommendation; } // <--- New Getter
}