package org.example.service;

import org.example.dto.WeatherDto;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import static org.example.utils.AppConfig.*;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class WeatherService {
    
    private final Logger log = LoggerFactory.getLogger(WeatherService.class);

    private final HttpClient client = HttpClient.newHttpClient();

    public WeatherDto fetchWeather(String city) throws Exception {
        log.info("Fetching weather data");
        if (city == null || city.isBlank()) {
            log.warn("provided empty city content");
            throw new IllegalArgumentException("City name cannot be empty");
        }

        String url = BASE_URL +
                "?q=" + city +
                "&units=metric" +
                "&appid=" + OPEN_WEATHER_API_KEY;


        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .GET()
                .build();

        HttpResponse<String> response =
                client.send(request, HttpResponse.BodyHandlers.ofString());

        if (response.statusCode() != 200) {
            log.warn(response.body());
            throw new RuntimeException("City not found");
        }

        log.info("weather data fetched successfully");
        return parseWeatherResponse(response.body());
    }

    private WeatherDto parseWeatherResponse(String json) {
        WeatherDto dto = new WeatherDto();
        
        try {
            dto.setCityName(extractValue(json, "\"name\":\"", "\""));
            dto.setTemperature(Double.parseDouble(extractValue(json, "\"temp\":", ",")));
            dto.setFeelsLike(Double.parseDouble(extractValue(json, "\"feels_like\":", ",")));
            dto.setHumidity(Integer.parseInt(extractValue(json, "\"humidity\":", ",")));
            dto.setWindSpeed(Double.parseDouble(extractValue(json, "\"speed\":", ",")));
            dto.setPressure(Integer.parseInt(extractValue(json, "\"pressure\":", ",")));
            
            String description = extractValue(json, "\"description\":\"", "\"");
            dto.setDescription(description.substring(0, 1).toUpperCase() + description.substring(1));
            
            dto.setIcon(extractValue(json, "\"icon\":\"", "\""));
            
        } catch (Exception e) {
            log.error("Error parsing weather response", e);
            throw new RuntimeException("Failed to parse weather data");
        }
        
        return dto;
    }

    private String extractValue(String json, String startPattern, String endPattern) {
        int startIndex = json.indexOf(startPattern);
        if (startIndex == -1) {
            throw new RuntimeException("Invalid response format");
        }
        
        startIndex += startPattern.length();
        int endIndex = json.indexOf(endPattern, startIndex);
        
        if (endIndex == -1) {
            endIndex = json.length();
        }
        
        return json.substring(startIndex, endIndex).trim();
    }
}
