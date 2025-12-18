package com.iprq.catchmytrip.model;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Positive;
import java.util.List;

public record BookingDetails(
        @Valid TransportOption transportOption,
        @NotEmpty @Valid List<PassengerInfo> passengers,
        @NotBlank @Email String contactEmail,
        @NotBlank String contactPhone,
        @Positive int totalPrice
) {
}
