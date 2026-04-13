# Meteo App Java

Questa è una semplice applicazione meteo sviluppata in Java con Visual Studio Code.

## Cosa fa il progetto
L'utente inserisce il nome di una città nel terminale.  
L'app usa la Geocoding API di Open-Meteo per ottenere latitudine e longitudine, poi usa queste coordinate per recuperare i dati meteo attuali.

## Funzionalità
- Inserimento del nome di una città
- Recupero coordinate geografiche
- Recupero temperatura attuale
- Recupero velocità del vento
- Gestione errori per input non valido o città non trovata

## Struttura del progetto
- `Main.java` → avvia l'app
- `OpenMeteoClient.java` → gestisce le chiamate API
- `WeatherService.java` → gestisce la logica dell'app
- `WeatherData.java` → rappresenta i dati meteo
- `ConsoleView.java` → mostra i risultati nel terminale

## Come eseguire il progetto
1. Apri il progetto in Visual Studio Code
2. Apri il file `Main.java`
3. Esegui il programma con Run Java
4. Inserisci il nome di una città quando richiesto

## Esempio di output
Inserisci il nome di una città: Roma

Meteo attuale di Roma:
Temperatura: 22.3°C
Velocità del vento: 11.4 km/h
Coordinate: 41.8919, 12.5113