
package com.weather;

import javafx.application.Application;
import javafx.application.Platform;

import javafx.collections.FXCollections;

import javafx.geometry.Insets;
import javafx.geometry.Pos;

import javafx.scene.Scene;
import javafx.scene.chart.LineChart;
import javafx.scene.chart.NumberAxis;
import javafx.scene.chart.XYChart;

import javafx.scene.control.Button;
import javafx.scene.control.Label;

import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

import javafx.stage.Stage;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

public class DashboardApp extends Application {

    // Weather API coordinates
    private static final double CHENNAI_LAT = 13.0827;
    private static final double CHENNAI_LON = 80.2707;

    private static final double MANNARGUDI_LAT = 10.6667;
    private static final double MANNARGUDI_LON = 79.4500;

    private final HttpClient client =
            HttpClient.newHttpClient();

    private final ObjectMapper mapper =
            new ObjectMapper();

    // Background thread for API requests
    private final ScheduledExecutorService executor =
            Executors.newSingleThreadScheduledExecutor();

    private ScheduledFuture<?> scheduledTask;

    private boolean running = false;

    // Weather labels
    private Label chennaiTemp;
    private Label chennaiHumidity;
    private Label chennaiWind;
    private Label chennaiCondition;

    private Label mannargudiTemp;
    private Label mannargudiHumidity;
    private Label mannargudiWind;
    private Label mannargudiCondition;

    private Label statusLabel;
    private Label lastUpdatedLabel;

    // Chart
    private XYChart.Series<Number, Number> chennaiSeries;
    private XYChart.Series<Number, Number> mannargudiSeries;

    private int readingNumber = 0;

    @Override
    public void start(Stage stage) {

        Label heading = new Label(
                "REAL-TIME WEATHER DASHBOARD"
        );

        heading.setStyle(
                "-fx-font-size: 25px;" +
                "-fx-font-weight: bold;" +
                "-fx-text-fill: #17365D;"
        );

        // Chennai card
        VBox chennaiCard = createCityCard(
                "CHENNAI",
                true
        );

        // Mannargudi card
        VBox mannargudiCard = createCityCard(
                "MANNARGUDI",
                false
        );

        HBox cityCards = new HBox(
                25,
                chennaiCard,
                mannargudiCard
        );

        cityCards.setAlignment(Pos.CENTER);

        // Buttons
        Button startButton = new Button("Start");

        Button stopButton = new Button("Stop");

        Button refreshButton = new Button("Refresh");

        startButton.setStyle(
                "-fx-background-color: #27AE60;" +
                "-fx-text-fill: white;" +
                "-fx-font-size: 14px;"
        );

        stopButton.setStyle(
                "-fx-background-color: #E74C3C;" +
                "-fx-text-fill: white;" +
                "-fx-font-size: 14px;"
        );

        refreshButton.setStyle(
                "-fx-background-color: #2980B9;" +
                "-fx-text-fill: white;" +
                "-fx-font-size: 14px;"
        );

        startButton.setOnAction(e -> startUpdates());

        stopButton.setOnAction(e -> stopUpdates());

        refreshButton.setOnAction(e -> refreshWeather());

        HBox buttonBox = new HBox(
                20,
                startButton,
                stopButton,
                refreshButton
        );

        buttonBox.setAlignment(Pos.CENTER);

        statusLabel = new Label("Status: Stopped");

        statusLabel.setStyle(
                "-fx-font-size: 15px;" +
                "-fx-font-weight: bold;"
        );

        lastUpdatedLabel = new Label(
                "Last updated: Not yet"
        );

        // Chart axes
        NumberAxis xAxis = new NumberAxis();

        xAxis.setLabel("Reading Number");

        NumberAxis yAxis = new NumberAxis();

        yAxis.setLabel("Humidity (%)");

        LineChart<Number, Number> chart =
                new LineChart<>(xAxis, yAxis);

        chart.setTitle(
                "Chennai vs Mannargudi Humidity"
        );

        chart.setAnimated(false);

        chart.setCreateSymbols(true);

        chennaiSeries =
                new XYChart.Series<>();

        chennaiSeries.setName("Chennai");

        mannargudiSeries =
                new XYChart.Series<>();

        mannargudiSeries.setName("Mannargudi");

        chart.setData(
                FXCollections.observableArrayList(
                        chennaiSeries,
                        mannargudiSeries
                )
        );

        chart.setPrefHeight(350);

        Label attribution = new Label(
                "Weather data by Open-Meteo.com"
        );

        attribution.setStyle(
                "-fx-font-size: 11px;" +
                "-fx-text-fill: gray;"
        );

        VBox root = new VBox(
                20,
                heading,
                cityCards,
                buttonBox,
                statusLabel,
                lastUpdatedLabel,
                chart,
                attribution
        );

        root.setPadding(new Insets(25));

        root.setAlignment(Pos.CENTER);

        root.setStyle(
                "-fx-background-color: #F2F6FC;"
        );

        Scene scene = new Scene(root, 950, 850);

        stage.setTitle(
                "Chennai and Mannargudi Weather Dashboard"
        );

        stage.setScene(scene);

        stage.show();

        // Fetch weather immediately when app opens
        refreshWeather();
    }

    // Create weather card
    private VBox createCityCard(
            String city,
            boolean isChennai
    ) {

        Label cityName = new Label(city);

        cityName.setStyle(
                "-fx-font-size: 21px;" +
                "-fx-font-weight: bold;" +
                "-fx-text-fill: #1A5276;"
        );

        Label temp = new Label("Temperature: Loading...");

        Label humidity = new Label("Humidity: Loading...");

        Label wind = new Label("Wind Speed: Loading...");

        Label condition = new Label("Condition: Loading...");

        temp.setStyle("-fx-font-size: 15px;");
        humidity.setStyle("-fx-font-size: 15px;");
        wind.setStyle("-fx-font-size: 15px;");
        condition.setStyle("-fx-font-size: 15px;");

        if (isChennai) {

            chennaiTemp = temp;
            chennaiHumidity = humidity;
            chennaiWind = wind;
            chennaiCondition = condition;

        } else {

            mannargudiTemp = temp;
            mannargudiHumidity = humidity;
            mannargudiWind = wind;
            mannargudiCondition = condition;
        }

        VBox card = new VBox(
                15,
                cityName,
                temp,
                humidity,
                wind,
                condition
        );

        card.setAlignment(Pos.CENTER_LEFT);

        card.setPadding(new Insets(20));

        card.setPrefWidth(390);

        card.setStyle(
                "-fx-background-color: white;" +
                "-fx-background-radius: 15;" +
                "-fx-border-color: #D5DBDB;" +
                "-fx-border-radius: 15;"
        );

        return card;
    }

    // Fetch weather from Open-Meteo
    private WeatherData fetchWeather(
            double latitude,
            double longitude
    ) throws Exception {

        String url =
                "https://api.open-meteo.com/v1/forecast"
                + "?latitude=" + latitude
                + "&longitude=" + longitude
                + "&current=temperature_2m"
                + ",relative_humidity_2m"
                + ",weather_code"
                + ",wind_speed_10m"
                + "&timezone=Asia%2FKolkata";

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .GET()
                .build();

        HttpResponse<String> response =
                client.send(
                        request,
                        HttpResponse.BodyHandlers.ofString()
                );

        if (response.statusCode() != 200) {

            throw new RuntimeException(
                    "API error: HTTP " + response.statusCode()
            );
        }

        JsonNode root = mapper.readTree(
                response.body()
        );

        JsonNode current = root.path("current");

        if (current.isMissingNode()) {
            throw new RuntimeException(
                    "Weather data not available"
            );
        }

        double temperature =
                current.path("temperature_2m").asDouble();

        double humidity =
                current.path("relative_humidity_2m").asDouble();

        double wind =
                current.path("wind_speed_10m").asDouble();

        int weatherCode =
                current.path("weather_code").asInt();

        String condition =
                getWeatherCondition(weatherCode);

        return new WeatherData(
                temperature,
                humidity,
                wind,
                condition
        );
    }

    // Convert weather code into readable condition
    private String getWeatherCondition(int code) {

        if (code == 0) {
            return "Clear Sky";
        }

        if (code == 1 || code == 2 || code == 3) {
            return "Partly Cloudy";
        }

        if (code == 45 || code == 48) {
            return "Fog";
        }

        if (code == 51 || code == 53 || code == 55) {
            return "Drizzle";
        }

        if (code == 56 || code == 57) {
            return "Freezing Drizzle";
        }

        if (code == 61 || code == 63 || code == 65) {
            return "Rain";
        }

        if (code == 66 || code == 67) {
            return "Freezing Rain";
        }

        if (code == 71 || code == 73 || code == 75) {
            return "Snowfall";
        }

        if (code == 77) {
            return "Snow Grains";
        }

        if (code == 80 || code == 81 || code == 82) {
            return "Rain Showers";
        }

        if (code == 85 || code == 86) {
            return "Snow Showers";
        }

        if (code == 95) {
            return "Thunderstorm";
        }

        if (code == 96 || code == 99) {
            return "Thunderstorm with Hail";
        }

        return "Unknown";
    }

    // Start automatic updates every 5 minutes
    private void startUpdates() {

        if (running) {
            return;
        }

        running = true;

        statusLabel.setText(
                "Status: Running - Updates every 5 minutes"
        );

        scheduledTask = executor.scheduleAtFixedRate(
                this::fetchBothCities,
                0,
                5,
                TimeUnit.MINUTES
        );
    }

    // Stop automatic updates
    private void stopUpdates() {

        running = false;

        if (scheduledTask != null) {

            scheduledTask.cancel(false);

            scheduledTask = null;
        }

        statusLabel.setText("Status: Stopped");
    }

    // Manual refresh
    private void refreshWeather() {

        statusLabel.setText(
                running
                ? "Status: Running - Manual refresh..."
                : "Status: Stopped - Manual refresh..."
        );

        executor.execute(this::fetchBothCities);
    }

    // Fetch both city weather readings
    private void fetchBothCities() {

        WeatherData chennai = null;

        WeatherData mannargudi = null;

        String errorMessage = "";

        try {

            chennai = fetchWeather(
                    CHENNAI_LAT,
                    CHENNAI_LON
            );

        } catch (Exception e) {

            errorMessage +=
                    "Chennai: " + e.getMessage() + ". ";
        }

        try {

            mannargudi = fetchWeather(
                    MANNARGUDI_LAT,
                    MANNARGUDI_LON
            );

        } catch (Exception e) {

            errorMessage +=
                    "Mannargudi: " + e.getMessage();
        }

        final WeatherData finalChennai = chennai;

        final WeatherData finalMannargudi = mannargudi;

        final String finalError = errorMessage;

        Platform.runLater(() -> {

            if (finalChennai != null) {

                updateCity(
                        finalChennai,
                        true
                );
            }

            if (finalMannargudi != null) {

                updateCity(
                        finalMannargudi,
                        false
                );
            }

            // Add chart point only if both readings succeeded
            if (finalChennai != null &&
                finalMannargudi != null) {

                readingNumber++;

                chennaiSeries.getData().add(
                        new XYChart.Data<>(
                                readingNumber,
                                finalChennai.temperature()
                        )
                );

                mannargudiSeries.getData().add(
                        new XYChart.Data<>(
                                readingNumber,
                                finalMannargudi.temperature()
                        )
                );

                // Keep only last 24 readings
                if (chennaiSeries.getData().size() > 24) {

                    chennaiSeries.getData().remove(0);

                    mannargudiSeries.getData().remove(0);
                }
            }

            String time = LocalTime.now().format(
                    DateTimeFormatter.ofPattern("HH:mm:ss")
            );

            lastUpdatedLabel.setText(
                    "Last updated: " + time
            );

            if (finalError.isEmpty()) {

                statusLabel.setText(
                        running
                        ? "Status: Running - Weather updated"
                        : "Status: Stopped - Weather refreshed"
                );

            } else {

                statusLabel.setText(
                        "Weather update issue: " + finalError
                );
            }
        });
    }

    // Update city details on screen
    private void updateCity(
            WeatherData data,
            boolean isChennai
    ) {

        if (isChennai) {

            chennaiTemp.setText(
                    String.format(
                            "Temperature: %.1f °C",
                            data.temperature()
                    )
            );

            chennaiHumidity.setText(
                    String.format(
                            "Humidity: %.0f %%",
                            data.humidity()
                    )
            );

            chennaiWind.setText(
                    String.format(
                            "Wind Speed: %.1f km/h",
                            data.windSpeed()
                    )
            );

            chennaiCondition.setText(
                    "Condition: " + data.condition()
            );

        } else {

            mannargudiTemp.setText(
                    String.format(
                            "Temperature: %.1f °C",
                            data.temperature()
                    )
            );

            mannargudiHumidity.setText(
                    String.format(
                            "Humidity: %.0f %%",
                            data.humidity()
                    )
            );

            mannargudiWind.setText(
                    String.format(
                            "Wind Speed: %.1f km/h",
                            data.windSpeed()
                    )
            );

            mannargudiCondition.setText(
                    "Condition: " + data.condition()
            );
        }
    }

    @Override
    public void stop() {

        running = false;

        if (scheduledTask != null) {
            scheduledTask.cancel(false);
        }

        executor.shutdownNow();
    }

    // Weather data model
   

    public static void main(String[] args) {

        launch(args);
    }
}
