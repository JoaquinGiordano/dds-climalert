package com.jg.climalert.components.impl;

import com.jg.climalert.components.WeatherProvider;
import com.jg.climalert.models.entities.Weather;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDateTime;
import java.util.concurrent.ThreadLocalRandom;

@Component
public class WeatherMockAdapterImpl implements WeatherProvider {

    private double getRandomDouble(double min, double max){
        return BigDecimal.valueOf( ThreadLocalRandom.current().nextDouble(min, max)).setScale(1, RoundingMode.HALF_UP).doubleValue();
    }

    private int getRandomInt(int min, int max){
        return ThreadLocalRandom.current().nextInt(min, max);
    }

    @Override
    public Weather getCurrentWeather(String location) {
        return new Weather(
                getRandomDouble(35.0,40.0),
                getRandomInt(50, 70),
                getRandomInt(0, 100),
                "E",
                getRandomDouble(14.0,21.0),
                LocalDateTime.now()
        );
    }
}
