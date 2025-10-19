package com.example.weatherdemo.service;

import java.io.IOException;
import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class WeatherService {
    private final HttpClient client = HttpClient.newHttpClient();

    @Value("${openweathermap.api.key}")
    private String apiKey;

    // Returns raw JSON string from OpenWeatherMap or throws IOException/InterruptedException
    public String getWeatherByCity(String city) throws IOException, InterruptedException {
        String q = URLEncoder.encode(city, StandardCharsets.UTF_8);
        String url = String.format("https://api.openweathermap.org/data/2.5/weather?q=%s&appid=%s&units=metric", q, apiKey);
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .GET()
                .build();

        HttpResponse<String> resp = client.send(request, HttpResponse.BodyHandlers.ofString());
        if (resp.statusCode() >= 200 && resp.statusCode() < 300) {
            return resp.body();
        } else {
            throw new IOException("OpenWeatherMap returned status " + resp.statusCode() + ": " + resp.body());
        }
    }
}
