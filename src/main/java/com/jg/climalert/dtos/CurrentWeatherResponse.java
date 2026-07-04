package com.jg.climalert.dtos;


import java.time.LocalDateTime;

public record CurrentWeatherResponse (
    double temp_c,
    int humidity,
    int chance_of_rain,
    String wind_dir,
    double wind_kph,
    String last_updated
){}
