package com.iprq.catchmytrip.services;

import com.iprq.catchmytrip.model.AuthUser;
import com.iprq.catchmytrip.model.BookingConfirmation;
import com.iprq.catchmytrip.model.BookingDetails;
import com.iprq.catchmytrip.model.BookingStatus;
import com.iprq.catchmytrip.repository.BookingRepository;
import java.time.Instant;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import org.springframework.stereotype.Service;

@Service
public class BookingService {

    private final BookingRepository bookingRepository;

    public BookingService(BookingRepository bookingRepository) {
        this.bookingRepository = bookingRepository;
    }

    public BookingConfirmation createBooking(BookingDetails details, AuthUser user) {
        String bookingId = "BK" + UUID.randomUUID().toString().replace("-", "").substring(0, 10).toUpperCase();
        BookingConfirmation confirmation = new BookingConfirmation(
                bookingId,
                user != null ? user.id() : null,
                user != null ? user.email() : details.contactEmail(),
                BookingStatus.CONFIRMED,
                details,
                Instant.now()
        );
        return bookingRepository.save(confirmation);
    }

    public Optional<BookingConfirmation> findById(String bookingId) {
        return bookingRepository.findById(bookingId);
    }

    public List<BookingConfirmation> findByUser(AuthUser user) {
        if (user == null) {
            return List.of();
        }
        return bookingRepository.findByUserId(user.id());
    }
}
