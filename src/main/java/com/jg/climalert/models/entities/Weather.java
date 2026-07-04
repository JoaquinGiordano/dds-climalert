package com.jg.climalert.models.entities;

import java.time.LocalDateTime;

public record Weather(
        double temperature,
        int humidity,
        int chance_of_rain,
        String wind_dir,
        double wind_speed,
        LocalDateTime last_updated
) {
}
