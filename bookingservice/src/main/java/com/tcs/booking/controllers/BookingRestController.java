package com.tcs.booking.controllers;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.tcs.booking.request.dto.BookingRequestDTO;
import com.tcs.booking.response.dto.BookingResponseDTO;
import com.tcs.booking.service.BookingService;
import com.tcs.bookingexceptions.BusinessException;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/bookings")
public class BookingRestController {
    private final BookingService bookingService;

    public BookingRestController(BookingService bookingService) {
        this.bookingService = bookingService;
    }
    
    // ================= USER ================= //

    @PostMapping
    public ResponseEntity<BookingResponseDTO> book(
            @RequestHeader("X-User-Id") Long userId,
            @RequestHeader("X-User-Email") String email,
            @RequestHeader("X-User-Role") String role,
            @Valid @RequestBody BookingRequestDTO dto) {

        validateUser(role);

        BookingResponseDTO response =
                bookingService.createBooking(userId, email, dto);

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping("/my")
    public ResponseEntity<List<BookingResponseDTO>> myBookings(
            @RequestHeader("X-User-Id") Long userId,
            @RequestHeader("X-User-Role") String role) {

        validateUser(role);

        return ResponseEntity.ok(
                bookingService.getBookingsByUser(userId)
        );
    }

    @GetMapping("/my/past")
    public ResponseEntity<List<BookingResponseDTO>> myPastBookings(
            @RequestHeader("X-User-Id") Long userId,
            @RequestHeader("X-User-Role") String role) {

        validateUser(role);

        return ResponseEntity.ok(
                bookingService.getPastBookingsForUser(userId)
        );
    }

    @PutMapping("/{id}/cancel")
    public ResponseEntity<Void> cancel(
            @PathVariable Long id,
            @RequestHeader("X-User-Role") String role) {

        validateUser(role);

        bookingService.cancelBooking(id);

        return ResponseEntity.noContent().build();   // 204
    }

    // ================= ADMIN ================= //

    @GetMapping("/admin/all")
    public ResponseEntity<List<BookingResponseDTO>> all(
            @RequestHeader("X-User-Role") String role) {

        validateAdmin(role);

        return ResponseEntity.ok(
                bookingService.getAllBookingsForAdmin()
        );
    }

    @GetMapping("/admin/cancelled")
    public ResponseEntity<List<BookingResponseDTO>> cancelled(
            @RequestHeader("X-User-Role") String role) {

        validateAdmin(role);

        return ResponseEntity.ok(
                bookingService.getCancelledBookingsForAdmin()
        );
    }

    @GetMapping("/admin/past")
    public ResponseEntity<List<BookingResponseDTO>> past(
            @RequestHeader("X-User-Role") String role) {

        validateAdmin(role);

        return ResponseEntity.ok(
                bookingService.getPastBookingsForAdmin()
        );
    }

    @GetMapping("/admin/upcoming")
    public ResponseEntity<List<BookingResponseDTO>> upcoming(
            @RequestHeader("X-User-Role") String role) {

        validateAdmin(role);

        return ResponseEntity.ok(
                bookingService.getUpcomingBookingsForAdmin()
        );
    }

    // -------- ADMIN → USER FILTERS ---------- //

    @GetMapping("/admin/user/{id}")
    public ResponseEntity<List<BookingResponseDTO>> userBookings(
            @PathVariable Long id,
            @RequestHeader("X-User-Role") String role) {

        validateAdmin(role);

        return ResponseEntity.ok(
                bookingService.getBookingsByUserForAdmin(id)
        );
    }

    @GetMapping("/admin/user/{id}/past")
    public ResponseEntity<List<BookingResponseDTO>> userPast(
            @PathVariable Long id,
            @RequestHeader("X-User-Role") String role) {

        validateAdmin(role);

        return ResponseEntity.ok(
                bookingService.getUserPastBookingsForAdmin(id)
        );
    }

    @GetMapping("/admin/user/{id}/cancelled")
    public ResponseEntity<List<BookingResponseDTO>> userCancelled(
            @PathVariable Long id,
            @RequestHeader("X-User-Role") String role) {

        validateAdmin(role);

        return ResponseEntity.ok(
                bookingService.getUserCancelledBookingsForAdmin(id)
        );
    }

    @GetMapping("/admin/user/{id}/active")
    public ResponseEntity<List<BookingResponseDTO>> userActive(
            @PathVariable Long id,
            @RequestHeader("X-User-Role") String role) {

        validateAdmin(role);

        return ResponseEntity.ok(
                bookingService.getUserActiveBookingsForAdmin(id)
        );
    }

    // ================= VALIDATIONS ================= //

    private void validateUser(String role) {
        if (!"USER".equalsIgnoreCase(role)) {
            throw new BusinessException("USER role required");
        }
    }

    private void validateAdmin(String role) {
        if (!"ADMIN".equalsIgnoreCase(role)) {
            throw new BusinessException("ADMIN role required");
        }
    }
}
