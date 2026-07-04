package com.jg.climalert.models.repositories;

import com.jg.climalert.models.entities.Weather;
import org.springframework.stereotype.Repository;

@Repository
public interface WeatherRepository {
    Weather getLastWeather();
    void save(Weather weather);
}
