package com.iprq.catchmytrip.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

public enum BookingStatus {
    CONFIRMED("confirmed"),
    PENDING("pending"),
    FAILED("failed");

    private final String value;

    BookingStatus(String value) {
        this.value = value;
    }

    @JsonCreator
    public static BookingStatus fromValue(String value) {
        if (value == null) {
            return null;
        }
        for (BookingStatus status : values()) {
            if (status.value.equalsIgnoreCase(value)) {
                return status;
            }
        }
        throw new IllegalArgumentException("Unsupported booking status: " + value);
    }

    @JsonValue
    public String getValue() {
        return value;
    }
}
