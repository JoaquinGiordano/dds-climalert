package com.jg.climalert.services;

import com.jg.climalert.components.WeatherProvider;
import com.jg.climalert.models.entities.Weather;
import com.jg.climalert.models.repositories.WeatherRepository;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.scheduling.annotation.Async;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;


@Service
public class WeatherService {

    private final WeatherProvider weatherProvider;
    private final WeatherRepository weatherRepository;
    private LocalDateTime lastUpdate;

    @Value("${weatherapi.location}")
    private String location;

    public WeatherService(
            //@Qualifier("weatherMockAdapterImpl")
            WeatherProvider weatherProvider,
            WeatherRepository weatherRepository
    ) {
        this.weatherProvider = weatherProvider;
        this.weatherRepository = weatherRepository;

    }

    @Async
    @Scheduled(cron = "0 */5 * * * *")
    public void getWeatherData(){
        Weather weather = weatherProvider.getCurrentWeather(location);

        if(lastUpdate == null || !lastUpdate.isEqual(weather.last_updated())){
            weatherRepository.save(weather);
            lastUpdate = weather.last_updated();
        }
    }



}
