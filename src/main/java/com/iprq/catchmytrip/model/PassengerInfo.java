package com.iprq.catchmytrip.model;

import jakarta.validation.constraints.NotBlank;

public record PassengerInfo(
        @NotBlank String firstName,
        @NotBlank String lastName,
        String email,
        String phone
) {
}
