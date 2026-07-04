package com.jg.climalert.models.entities.impl;

import com.jg.climalert.models.entities.Alert;
import com.jg.climalert.models.entities.Weather;

public class WeatherAlert implements Alert {

    private final Weather weather;

    public WeatherAlert(Weather weather) {
        this.weather = weather;
    }

    @Override
    public String getSubject() {
        return "Alerta Meteorológica!";
    }

    @Override
    public String getText() {
        return  """
                    Hay una alerta meteorológica, tener cuidado!
    
                    Temperatura: %.1f°C
                    Humedad: %d%%
                    Probabilidad de Lluvia: %d%%
                    Dirección del viento: %s
                    Velocidad del viento: %.1f km/h
    
                    """
                .formatted(
                        weather.temperature(),
                        weather.humidity(),
                        weather.chance_of_rain(),
                        weather.wind_dir(),
                        weather.wind_speed()
                );
    }
}
