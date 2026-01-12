package com.tcs.booking.service.impl;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.tcs.booking.clients.EventClient;
import com.tcs.booking.entities.Booking;
import com.tcs.booking.enums.BookingStatus;
import com.tcs.booking.mappers.BookingMapper;
import com.tcs.booking.repositories.BookingRepository;
import com.tcs.booking.request.dto.BookingRequestDTO;
import com.tcs.booking.request.dto.SeatReleaseRequestDTO;
import com.tcs.booking.request.dto.SeatReserveRequestDTO;
import com.tcs.booking.response.dto.BookingResponseDTO;
import com.tcs.booking.response.dto.SeatReserveResponseDTO;
import com.tcs.booking.response.dto.ZonePriceResponseDTO;
import com.tcs.booking.service.BookingService;
import com.tcs.bookingexceptions.BusinessException;
import com.tcs.bookingexceptions.ResourceNotFoundException;

import jakarta.transaction.Transactional;

@Service
@Transactional
public class BookingServiceImpl implements BookingService {

	private final BookingRepository bookingRepository;
	private final EventClient eventClient;

	public BookingServiceImpl(BookingRepository bookingRepository, EventClient eventClient) {
		this.bookingRepository = bookingRepository;
		this.eventClient = eventClient;
	}

	@Override
	public BookingResponseDTO createBooking(
			Long userId, 
			String email, 
			BookingRequestDTO dto) {
		
        // Validate tickets count
        if (dto.getTickets() <= 0) {
            throw new BusinessException("Tickets must be greater than zero");
        }
        
        ZonePriceResponseDTO priceResponse =
                eventClient.getZonePrice(dto.getEventId(), dto.getZoneId())
                        .getBody();
        
        if (priceResponse == null) {
            throw new BusinessException("Invalid event or zone");
        }
        
        //  Calculate total price
        double totalPrice =
                priceResponse.getPricePerTicket() * dto.getTickets();
        
     // 3️ Reserve seats in Event Service
        SeatReserveRequestDTO reserveDTO = new SeatReserveRequestDTO();
        reserveDTO.setEventId(dto.getEventId());
        reserveDTO.setZoneId(dto.getZoneId());
        reserveDTO.setTickets(dto.getTickets());
        
        SeatReserveResponseDTO reserveResponse =
                eventClient.reserveSeats(reserveDTO);
     // 4️ Save booking
        Booking booking = new Booking();
        booking.setUserId(userId);
        booking.setUserEmail(email);
        booking.setEventId(dto.getEventId());
        booking.setZoneId(dto.getZoneId());
        booking.setTickets(dto.getTickets());
        booking.setPricePerTicket(priceResponse.getPricePerTicket());
        booking.setTotalAmount(totalPrice);
        booking.setStatus(BookingStatus.CONFIRMED);
        booking.setCreatedAt(LocalDateTime.now());

        Booking saved = bookingRepository.save(booking);
        return BookingMapper.toResponse(saved);
	}

	@Override
	public List<BookingResponseDTO> getBookingsByUser(Long userId) {
		return bookingRepository.findByUserId(userId)
                .stream()
                .map(BookingMapper::toResponse)
                .collect(Collectors.toList());
	}

	@Override
	public List<BookingResponseDTO> getPastBookingsForUser(Long userId) {
		  return bookingRepository.findByUserIdAndStatus(userId, BookingStatus.CONFIRMED)
	                .stream()
	                .filter(b -> {
	                    LocalDateTime end =
	                            eventClient.getEventEndTime(b.getEventId());
	                    return end.isBefore(LocalDateTime.now());
	                })
	                .map(BookingMapper::toResponse)
	                .toList();
	}

	@Override
	public List<BookingResponseDTO> getAllBookingsForAdmin() {
		  return bookingRepository.findAll()
	                .stream()
	                .map(BookingMapper::toResponse)
	                .toList();
	}

	@Override
	public List<BookingResponseDTO> getCancelledBookingsForAdmin() {
		 return bookingRepository.findByStatus(BookingStatus.CANCELLED)
	                .stream()
	                .map(BookingMapper::toResponse)
	                .toList();
	}

	@Override
	public List<BookingResponseDTO> getPastBookingsForAdmin() {
		return bookingRepository.findByStatus(BookingStatus.CONFIRMED)
                .stream()
                .filter(b -> {
                    LocalDateTime end =
                            eventClient.getEventEndTime(b.getEventId());
                    return end.isBefore(LocalDateTime.now());
                })
                .map(BookingMapper::toResponse)
                .toList();
	}

	@Override
	public List<BookingResponseDTO> getUpcomingBookingsForAdmin() {
		return bookingRepository.findByStatus(BookingStatus.CONFIRMED)
                .stream()
                .filter(b -> {
                    LocalDateTime end =
                            eventClient.getEventEndTime(b.getEventId());
                    return end.isAfter(LocalDateTime.now());
                })
                .map(BookingMapper::toResponse)
                .toList();
	}

	@Override
	public List<BookingResponseDTO> getBookingsByUserForAdmin(Long userId) {
		   return bookingRepository.findByUserId(userId)
	                .stream()
	                .map(BookingMapper::toResponse)
	                .toList();
	}

	@Override
	public List<BookingResponseDTO> getUserPastBookingsForAdmin(Long userId) {
		 return bookingRepository.findByUserIdAndStatus(userId, BookingStatus.CONFIRMED)
	                .stream()
	                .filter(b -> {
	                    LocalDateTime end =
	                            eventClient.getEventEndTime(b.getEventId());
	                    return end.isBefore(LocalDateTime.now());
	                })
	                .map(BookingMapper::toResponse)
	                .toList();
	}

	@Override
	public List<BookingResponseDTO> getUserCancelledBookingsForAdmin(Long userId) {
		  return bookingRepository.findByUserIdAndStatus(userId, BookingStatus.CANCELLED)
	                .stream()
	                .map(BookingMapper::toResponse)
	                .toList();
	}

	@Override
	public List<BookingResponseDTO> getUserActiveBookingsForAdmin(Long userId) {
		  return bookingRepository.findByUserIdAndStatus(userId, BookingStatus.CONFIRMED)
	                .stream()
	                .filter(b -> {
	                    LocalDateTime end =
	                            eventClient.getEventEndTime(b.getEventId());
	                    return end.isAfter(LocalDateTime.now());
	                })
	                .map(BookingMapper::toResponse)
	                .toList();
	}

	@Override
	public void cancelBooking(Long bookingId) {
		 Booking booking = bookingRepository.findById(bookingId)
	                .orElseThrow(() ->
	                        new ResourceNotFoundException("Booking not found"));

	        if (booking.getStatus() == BookingStatus.CANCELLED) {
	            throw new BusinessException("Booking already cancelled");
	        }
	     
	        // Release seats in Event Service
	        SeatReleaseRequestDTO releaseDTO = new SeatReleaseRequestDTO();
	        releaseDTO.setEventId(booking.getEventId());
	        releaseDTO.setZoneId(booking.getZoneId());
	        releaseDTO.setTickets(booking.getTickets());

	        eventClient.releaseSeats(releaseDTO);

	        booking.setStatus(BookingStatus.CANCELLED);
	        bookingRepository.save(booking);
	}

//	@Override
//	public BookingResponseDTO createBooking(Long userId,
//	        String email,BookingRequestDTO dto) {
//		// 1️ Fetch price from Event Service
//		ResponseEntity<ZonePriceResponseDTO> priceResponse = eventClient.getZonePrice(dto.getEventId(),
//				dto.getZoneId());
//
//		Double price = priceResponse.getBody().getPricePerTicket();
//
//		// 2️ Reserve seats
//		SeatRequestDTO seatRequest = new SeatRequestDTO();
//		seatRequest.setEventId(dto.getEventId());
//		seatRequest.setZoneId(dto.getZoneId());
//		seatRequest.setSeats(dto.getTickets());
//
//		eventClient.reserveSeats(seatRequest);
//
//		// 3️ Save booking
//		Booking booking = new Booking();
//		booking.setEventId(dto.getEventId());
//		booking.setZoneId(dto.getZoneId());
//		booking.setTickets(dto.getTickets());
//		booking.setPricePerTicket(price);
//		booking.setTotalAmount(price * dto.getTickets());
//		booking.setStatus(BookingStatus.CONFIRMED);
//		booking.setCreatedAt(LocalDateTime.now());
//		booking.setUserId(userId);
//		booking.setUserEmail(email);
//		Booking saved = bookingRepository.save(booking);
//
//		// 4️ Map response
//		BookingResponseDTO response = new BookingResponseDTO();
//		response.setBookingId(saved.getId());
//		response.setEventId(saved.getEventId());
//		response.setZoneId(saved.getZoneId());
//		response.setTickets(saved.getTickets());
//		response.setPricePerTicket(saved.getPricePerTicket());
//		response.setTotalAmount(saved.getTotalAmount());
//		response.setStatus(saved.getStatus());
//
//		return response;
//	}
//
//	@Override
//	public void cancelBooking(Long bookingId) {
//		Booking booking = bookingRepository.findById(bookingId)
//				.orElseThrow(() -> new ResourceNotFoundException("Booking not found"));
//
//		if (booking.getStatus() == BookingStatus.CANCELLED) {
//			throw new BusinessException("Booking already cancelled");
//		}
//
//		// Release seats
//		SeatRequestDTO seatRequest = new SeatRequestDTO();
//		seatRequest.setEventId(booking.getEventId());
//		seatRequest.setZoneId(booking.getZoneId());
//		seatRequest.setSeats(booking.getTickets());
//
//		eventClient.releaseSeats(seatRequest);
//
//		booking.setStatus(BookingStatus.CANCELLED);
//		bookingRepository.save(booking);
//	}

}
