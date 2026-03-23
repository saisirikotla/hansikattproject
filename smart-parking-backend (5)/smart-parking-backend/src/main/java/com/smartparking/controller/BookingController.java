package com.smartparking.controller;

import com.smartparking.dto.BookingDTO;
import com.smartparking.service.BookingService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/bookings")
public class BookingController {

    @Autowired
    private BookingService bookingService;

    @PostMapping
    public ResponseEntity<BookingDTO.BookingResponse> create(
            @Valid @RequestBody BookingDTO.CreateRequest req, Authentication auth) {
        return ResponseEntity.ok(bookingService.createBooking(req, auth.getName()));
    }

    @GetMapping("/my")
    public List<BookingDTO.BookingResponse> myBookings(Authentication auth) {
        return bookingService.getUserBookings(auth.getName());
    }

    @GetMapping
    @PreAuthorize("hasRole('ADMIN')")
    public List<BookingDTO.BookingResponse> allBookings() {
        return bookingService.getAllBookings();
    }

    @PatchMapping("/{id}/checkin")
    public ResponseEntity<BookingDTO.BookingResponse> checkIn(@PathVariable Long id) {
        return ResponseEntity.ok(bookingService.checkIn(id));
    }

    @PatchMapping("/{id}/checkout")
    public ResponseEntity<BookingDTO.BookingResponse> checkOut(@PathVariable Long id) {
        return ResponseEntity.ok(bookingService.checkOut(id));
    }

    @PatchMapping("/{id}/cancel")
    public ResponseEntity<BookingDTO.BookingResponse> cancel(@PathVariable Long id) {
        return ResponseEntity.ok(bookingService.cancelBooking(id));
    }
}
