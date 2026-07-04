package com.jg.climalert.components.impl;

import com.jg.climalert.dtos.WeatherApiResponse;
import com.jg.climalert.exceptions.WeatherProviderException;
import com.jg.climalert.models.entities.Weather;
import com.jg.climalert.components.WeatherProvider;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;


@Component
@Primary
public class WeatherApiAdapterImpl implements WeatherProvider {

    @Value("${weatherapi.baseUrl}")
    private String baseUrl;

    @Value("${weatherapi.apikey}")
    private String apiKey;

    private final RestTemplate restTemplate;


    public WeatherApiAdapterImpl(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    private UriComponentsBuilder getUrlForEndpoint(String endpoint){
        return UriComponentsBuilder
                .fromUriString(baseUrl)
                .path(endpoint)
                .queryParam("key",apiKey);
    }

    private String getUrlForWeatherFetching (String location){
        return getUrlForEndpoint("current.json")
                .queryParam("q",location)
                .build().toUriString();
    }

    public Weather getCurrentWeather(String location){
        try {
            WeatherApiResponse response = restTemplate.getForObject(getUrlForWeatherFetching(location), WeatherApiResponse.class);
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

            return new Weather(
                    response.current().temp_c(),
                    response.current().humidity(),
                    response.current().chance_of_rain(),
                    response.current().wind_dir(),
                    response.current().wind_kph(),
                    LocalDateTime.parse(response.current().last_updated(),formatter)
            );
        } catch (RuntimeException e) {
            throw new WeatherProviderException(
                    "Error obteniendo el clima desde WeatherAPI: " + e.getMessage()
            );
        }

    }



}
