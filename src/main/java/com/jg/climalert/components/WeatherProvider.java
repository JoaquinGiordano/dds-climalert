package com.jg.climalert.components;

import com.jg.climalert.models.entities.Weather;

public interface WeatherProvider {
    Weather getCurrentWeather(String location);
}
