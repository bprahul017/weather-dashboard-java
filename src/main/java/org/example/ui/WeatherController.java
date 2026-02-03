package org.example.ui;

import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import org.example.dto.WeatherDto;
import org.example.service.WeatherService;

import java.util.concurrent.CompletableFuture;

public class WeatherController {

    @FXML
    private TextField cityField;

    @FXML
    private Label resultLabel;

    @FXML
    private Button fetchButton;

    private final WeatherService weatherService = new WeatherService();

    @FXML
    private void onFetchWeather() {
        String city = cityField.getText();

        resultLabel.setText("Loading...");
        fetchButton.setDisable(true);

        CompletableFuture
                .supplyAsync(() -> {
                    try {
                        return weatherService.fetchWeather(city);
                    } catch (Exception e) {
                        throw new RuntimeException(e);
                    }
                })
                .thenAccept(weatherDto ->
                        Platform.runLater(() -> {
                            resultLabel.setText(formatWeatherInfo(weatherDto));
                            fetchButton.setDisable(false);
                        })
                )
                .exceptionally(ex -> {
                    Platform.runLater(() -> {
                        String errorMessage = ex.getCause().getMessage();
                        resultLabel.setText(errorMessage);
                        fetchButton.setDisable(false);
                    });
                    return null;
                });
    }

    private String formatWeatherInfo(WeatherDto weather) {
        return String.format(
                "📍 %s\n\n" +
                "🌡️ Temperature: %.1f°C\n" +
                "🤚 Feels Like: %.1f°C\n" +
                "☁️ Condition: %s\n\n" +
                "💧 Humidity: %d%%\n" +
                "💨 Wind Speed: %.1f m/s\n" +
                "🔽 Pressure: %d hPa",
                weather.getCityName(),
                weather.getTemperature(),
                weather.getFeelsLike(),
                weather.getDescription(),
                weather.getHumidity(),
                weather.getWindSpeed(),
                weather.getPressure()
        );
    }
}
