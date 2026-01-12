package com.tcs.booking.service;

import java.util.List;

import com.tcs.booking.request.dto.BookingRequestDTO;
import com.tcs.booking.response.dto.BookingResponseDTO;

public interface BookingService {
	BookingResponseDTO createBooking(
			Long userId,
	        String email,
	        BookingRequestDTO dto);
	
	List<BookingResponseDTO> getBookingsByUser(Long userId);
	List<BookingResponseDTO> getPastBookingsForUser(Long userId);

	List<BookingResponseDTO> getAllBookingsForAdmin();
	List<BookingResponseDTO> getCancelledBookingsForAdmin();
	List<BookingResponseDTO> getPastBookingsForAdmin();
	List<BookingResponseDTO> getUpcomingBookingsForAdmin();
	
	List<BookingResponseDTO> getBookingsByUserForAdmin(Long userId);
	List<BookingResponseDTO> getUserPastBookingsForAdmin(Long userId);
	List<BookingResponseDTO> getUserCancelledBookingsForAdmin(Long userId);
	List<BookingResponseDTO> getUserActiveBookingsForAdmin(Long userId);

	void cancelBooking(Long bookingId);
}
