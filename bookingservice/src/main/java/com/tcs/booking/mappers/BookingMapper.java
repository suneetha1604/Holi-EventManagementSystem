package com.tcs.booking.mappers;



import com.tcs.booking.entities.Booking;
import com.tcs.booking.response.dto.BookingResponseDTO;

public class BookingMapper {

    private BookingMapper() {
        // utility class
    }

    public static BookingResponseDTO toResponse(Booking booking) {

        BookingResponseDTO dto = new BookingResponseDTO();

        dto.setBookingId(booking.getId());
        dto.setUserId(booking.getUserId());
        dto.setUserEmail(booking.getUserEmail());

        dto.setEventId(booking.getEventId());
        dto.setZoneId(booking.getZoneId());

        dto.setTickets(booking.getTickets());
        dto.setPricePerTicket(booking.getPricePerTicket());
        dto.setTotalAmount(booking.getTotalAmount());

        dto.setStatus(booking.getStatus());
        dto.setBookedAt(booking.getCreatedAt());

        return dto;
    }
}
