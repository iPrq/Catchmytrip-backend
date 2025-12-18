package com.iprq.catchmytrip.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;

@Document(collection = "transport_options")
public record TransportOption(
        @Id String id,
        TransportType type,
        String operator,
        String operatorLogo,
        String from,
        String to,
        String departureTime,
        String arrivalTime,
        String duration,
        int price,
        String currency,
        @JsonProperty("class") @Field("class") String travelClass,
        int seatsAvailable,
        List<String> amenities,
        Integer stops,
        Boolean operatesDaily
) {
}
