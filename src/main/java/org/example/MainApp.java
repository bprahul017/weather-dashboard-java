package org.example;

import org.example.utils.AppConfig;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;


public class MainApp extends Application {

    private static final Logger log = LoggerFactory.getLogger(MainApp.class);

    @Override
    public void init() throws Exception {
        log.info("App Initializing");
        AppConfig.OPEN_WEATHER_API_KEY.toString();
    }

    @Override
    public void start(Stage stage) throws Exception {
        log.info("Starting JavaFX UI");
        FXMLLoader loader = new FXMLLoader(
                getClass().getResource("/org/example/ui/weather-view.fxml")
        );

        Scene scene = new Scene(loader.load(), 500, 400);
        scene.getStylesheets().add(
                getClass().getResource("/org/example/ui/style.css").toExternalForm()
        );

        stage.setTitle("Weather Dashboard");
        stage.setScene(scene);
        stage.show();
    }

    @Override
    public void stop() {
        log.info("Shutting down application");
    }

    public static void main(String[] args) {
        launch();
    }
}
