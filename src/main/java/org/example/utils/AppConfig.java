package org.example.utils;

import io.github.cdimascio.dotenv.Dotenv;

public final class AppConfig {

    private static final Dotenv dotenv;

    public static final String OPEN_WEATHER_API_KEY;
    public static final String BASE_URL;

    static {
        dotenv = Dotenv.configure()
                .ignoreIfMissing() // we'll validate manually
                .load();

        OPEN_WEATHER_API_KEY = require("OPEN_WEATHER_API_KEY");
        BASE_URL = dotenv.get("OPEN_WEATHER_BASE_URL", "https://api.openweathermap.org/data/2.5");
    }

    private static String require(String key) {
        String value = dotenv.get(key);
        if (value == null || value.isBlank()) {
            throw new IllegalStateException(
                    "Missing required environment variable: " + key +
                            "\n→ Add it to your .env file"
            );
        }
        return value;
    }

    private AppConfig() {}
}
