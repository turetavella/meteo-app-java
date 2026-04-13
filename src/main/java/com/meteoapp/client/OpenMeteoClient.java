package com.meteoapp.client;

import java.io.IOException;
import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;

public class OpenMeteoClient {

    private final HttpClient client;

    public OpenMeteoClient() {
        this.client = HttpClient.newHttpClient();
    }

    public String getCoordinatesJson(String city) throws IOException, InterruptedException {
        String encodedCity = URLEncoder.encode(city, StandardCharsets.UTF_8);

        String geoUrl = "https://geocoding-api.open-meteo.com/v1/search?name="
                + encodedCity + "&count=1&language=it&format=json";

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(geoUrl))
                .GET()
                .build();

        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

        if (response.statusCode() != 200) {
            throw new IOException("Errore nella richiesta geocoding. Codice HTTP: " + response.statusCode());
        }

        String body = response.body();
        if (body == null || body.isBlank()) {
            throw new IOException("Risposta geocoding vuota.");
        }

        return body;
    }

    public String getWeatherJson(double latitude, double longitude) throws IOException, InterruptedException {
        String weatherUrl = "https://api.open-meteo.com/v1/forecast?latitude="
                + latitude + "&longitude=" + longitude + "&current=temperature_2m,windspeed_10m";

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(weatherUrl))
                .GET()
                .build();

        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

        if (response.statusCode() != 200) {
            throw new IOException("Errore nella richiesta meteo. Codice HTTP: " + response.statusCode());
        }

        String body = response.body();
        if (body == null || body.isBlank()) {
            throw new IOException("Risposta meteo vuota.");
        }

        return body;
    }
}