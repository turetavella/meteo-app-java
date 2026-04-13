package com.meteoapp.view;

import com.meteoapp.model.WeatherData;

public class ConsoleView {

    public void showWeather(WeatherData weatherData) {
        System.out.println();
        System.out.println("Meteo attuale di " + weatherData.getCityName() + ":");
        System.out.println("Temperatura: " + weatherData.getTemperature() + "°C");
        System.out.println("Velocità del vento: " + weatherData.getWindSpeed() + " km/h");
        System.out.println("Coordinate: " + weatherData.getLatitude() + ", " + weatherData.getLongitude());
    }

    public void showError(String message) {
        System.out.println("Errore: " + message);
    }
}