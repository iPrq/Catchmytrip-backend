package com.iprq.catchmytrip.model;

import java.time.Instant;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "bookings")
public record BookingConfirmation(
        @Id String bookingId,
        String userId,
        String userEmail,
        BookingStatus status,
        BookingDetails details,
        Instant createdAt
) {
}
