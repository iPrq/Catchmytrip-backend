package com.iprq.catchmytrip.controller;

import com.iprq.catchmytrip.model.AuthUser;
import com.iprq.catchmytrip.model.BookingConfirmation;
import com.iprq.catchmytrip.model.BookingDetails;
import com.iprq.catchmytrip.services.AuthService;
import com.iprq.catchmytrip.services.BookingService;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/bookings")
public class BookingController {

    private final BookingService bookingService;
    private final AuthService authService;

    public BookingController(BookingService bookingService, AuthService authService) {
        this.bookingService = bookingService;
        this.authService = authService;
    }

    @PostMapping
    public BookingConfirmation createBooking(
            @Valid @RequestBody BookingDetails details,
            @RequestHeader(value = "Authorization", required = false) String authorization,
            @RequestParam(value = "token", required = false) String tokenParam) {
        AuthUser user = authService.verify(resolveToken(tokenParam, authorization)).orElse(null);
        return bookingService.createBooking(details, user);
    }

    @GetMapping("/{bookingId}")
    public ResponseEntity<BookingConfirmation> getBooking(@PathVariable String bookingId) {
        return bookingService.findById(bookingId)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @GetMapping("/me")
    public ResponseEntity<List<BookingConfirmation>> getMyBookings(
            @RequestHeader(value = "Authorization", required = false) String authorization,
            @RequestParam(value = "token", required = false) String tokenParam) {
        AuthUser user = authService.verify(resolveToken(tokenParam, authorization)).orElse(null);
        if (user == null) {
            return ResponseEntity.status(401).build();
        }
        return ResponseEntity.ok(bookingService.findByUser(user));
    }

    private String resolveToken(String tokenParam, String authorization) {
        if (tokenParam != null && !tokenParam.isBlank()) {
            return tokenParam;
        }
        if (authorization != null && authorization.toLowerCase().startsWith("bearer ")) {
            return authorization.substring("bearer ".length());
        }
        return null;
    }
}
