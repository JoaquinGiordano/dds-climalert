package com.jg.climalert.services;

import com.jg.climalert.exceptions.WeatherProviderException;
import com.jg.climalert.models.entities.Weather;
import com.jg.climalert.models.entities.impl.WeatherAlert;
import com.jg.climalert.models.repositories.WeatherRepository;
import org.springframework.scheduling.annotation.Async;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class AlertService {

    private final WeatherRepository weatherRepository;
    private LocalDateTime lastUpdate;
    private final EmailService emailService;

    private Boolean alertSent = false;

    public AlertService(WeatherRepository weatherRepository, EmailService emailService) {
        this.weatherRepository = weatherRepository;
        this.emailService = emailService;
    }

    @Async
    @Scheduled(cron = "0 */1 * * * *")
    public void checkAlert(){
        try{
            Weather weather = weatherRepository.getLastWeather();

            if(weather == null) return;

            if(lastUpdate != null && lastUpdate.isEqual(weather.last_updated())) return;

            if (weather.temperature() > 35 && weather.humidity() > 60 && !alertSent){
                emailService.sendAlert(new WeatherAlert(weather));
                lastUpdate = weather.last_updated();
                alertSent = true;
            }else if((weather.temperature() <= 35 || weather.humidity() <= 60) && alertSent){
                alertSent = false;
            }
        }catch (WeatherProviderException e){
            System.err.println("No se pudo obtener el clima: " + e.getMessage());
        }

    }
}

