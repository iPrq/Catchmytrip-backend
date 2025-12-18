package com.iprq.catchmytrip.model;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;

public record SearchParams(
        TransportType type,
        String from,
        String to,
        String date,
        @Min(1) @Max(9) int passengers,
        String returnDate
) {
}
