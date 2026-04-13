package com.meteoapp.service;

import java.io.IOException;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import com.meteoapp.client.OpenMeteoClient;
import com.meteoapp.model.WeatherData;

public class WeatherService {

    private final OpenMeteoClient openMeteoClient;

    public WeatherService() {
        this.openMeteoClient = new OpenMeteoClient();
    }

    public WeatherData getWeatherByCity(String city) throws IOException, InterruptedException {
        String geoJson = openMeteoClient.getCoordinatesJson(city);

        Double latitude = extractDouble(geoJson, "\"latitude\":\\s*(-?\\d+(?:\\.\\d+)?)");
        Double longitude = extractDouble(geoJson, "\"longitude\":\\s*(-?\\d+(?:\\.\\d+)?)");
        String foundCity = extractString(geoJson, "\"name\":\\s*\"([^\"]+)\"");

        if (latitude == null || longitude == null || foundCity == null) {
            throw new IOException("Città non trovata.");
        }

        String weatherJson = openMeteoClient.getWeatherJson(latitude, longitude);

        Double temperature = extractDouble(weatherJson, "\"temperature_2m\":\\s*(-?\\d+(?:\\.\\d+)?)");
        Double windSpeed = extractDouble(weatherJson, "\"windspeed_10m\":\\s*(-?\\d+(?:\\.\\d+)?)");

        if (temperature == null) {
            throw new IOException("Non sono riuscito a leggere la temperatura.");
        }

        if (windSpeed == null) {
            windSpeed = 0.0;
        }

        return new WeatherData(foundCity, latitude, longitude, temperature, windSpeed);
    }

    private Double extractDouble(String text, String regex) {
        Pattern pattern = Pattern.compile(regex);
        Matcher matcher = pattern.matcher(text);
        if (matcher.find()) {
            return Double.parseDouble(matcher.group(1));
        }
        return null;
    }

    private String extractString(String text, String regex) {
        Pattern pattern = Pattern.compile(regex);
        Matcher matcher = pattern.matcher(text);
        if (matcher.find()) {
            return matcher.group(1);
        }
        return null;
    }
}