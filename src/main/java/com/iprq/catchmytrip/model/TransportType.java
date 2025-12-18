package com.iprq.catchmytrip.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

public enum TransportType {
    FLIGHT("flight"),
    BUS("bus"),
    TRAIN("train");

    private final String value;

    TransportType(String value) {
        this.value = value;
    }

    @JsonCreator
    public static TransportType fromValue(String value) {
        if (value == null) {
            return null;
        }
        for (TransportType type : values()) {
            if (type.value.equalsIgnoreCase(value)) {
                return type;
            }
        }
        throw new IllegalArgumentException("Unsupported transport type: " + value);
    }

    @JsonValue
    public String getValue() {
        return value;
    }
}
