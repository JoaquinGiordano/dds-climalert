package com.jg.climalert.models.repositories.impl;

import com.jg.climalert.models.entities.Weather;
import com.jg.climalert.models.repositories.WeatherRepository;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;


@Repository
public class WeatherRepositoryImpl implements WeatherRepository {
    private final List<Weather> seed = new ArrayList<>();

    @Override
    public Weather getLastWeather() {

        return !seed.isEmpty() ? seed.getLast() : null;
    }

    @Override
    public void save(Weather weather) {
        seed.add(weather);
    }
}
