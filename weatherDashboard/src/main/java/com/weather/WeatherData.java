
package com.weather;

public record WeatherData(
        double temperature,
        double humidity,
        double windSpeed,
        String condition
) {
}
