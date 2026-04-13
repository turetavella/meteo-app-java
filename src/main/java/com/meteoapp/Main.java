package com.meteoapp;

import java.util.Scanner;

import com.meteoapp.model.WeatherData;
import com.meteoapp.service.WeatherService;
import com.meteoapp.view.ConsoleView;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        WeatherService weatherService = new WeatherService();
        ConsoleView view = new ConsoleView();

        try {
            System.out.print("Inserisci il nome di una città: ");
            String city = scanner.nextLine();

            if (city == null || city.trim().isEmpty()) {
                view.showError("Devi inserire il nome di una città.");
                return;
            }

            WeatherData weatherData = weatherService.getWeatherByCity(city.trim());
            view.showWeather(weatherData);

        } catch (Exception e) {
            view.showError(e.getMessage());
        } finally {
            scanner.close();
        }
    }
}