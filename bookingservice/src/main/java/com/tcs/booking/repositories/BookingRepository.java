package com.tcs.booking.repositories;


import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.tcs.booking.entities.Booking;
import com.tcs.booking.enums.BookingStatus;

public interface BookingRepository extends JpaRepository<Booking,Long> {

	    List<Booking> findByUserId(Long userId);

	    List<Booking> findByStatus(BookingStatus status);

		List<Booking> findByUserIdAndStatus(Long userId, BookingStatus confirmed);
}
