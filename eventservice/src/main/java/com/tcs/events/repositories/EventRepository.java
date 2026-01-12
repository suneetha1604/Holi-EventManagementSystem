package com.tcs.events.repositories;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.tcs.events.entities.Event;

public interface EventRepository extends JpaRepository<Event, Long> {
	List<Event> findByVenueCityIgnoreCase(String city);

    List<Event> findByVenueId(Long venueId);

    boolean existsByTitleAndVenueId(String title, Long venueId);
    
    @Query("""
            SELECT COUNT(e) > 0
            FROM Event e
            WHERE e.venue.id = :venueId
              AND e.startTime < :endTime
              AND e.endTime > :startTime
        """)
        boolean existsOverlappingEvent(
                @Param("venueId") Long venueId,
                @Param("startTime") LocalDateTime startTime,
                @Param("endTime") LocalDateTime endTime
        );
    
    
    
     @Query("""
    	    SELECT COUNT(e) > 0
    	    FROM Event e
    	    WHERE e.venue.id = :venueId
    	      AND e.id <> :eventId
    	      AND e.startTime < :endTime
    	      AND e.endTime > :startTime
    	""")
    	boolean existsOverlappingEventForUpdate(
    	        Long venueId,
    	        Long eventId,
    	        LocalDateTime startTime,
    	        LocalDateTime endTime
    	);
    
    
       @Query("""
    	    SELECT e FROM Event e
    	    WHERE (:city IS NULL OR LOWER(e.venue.city) LIKE LOWER(CONCAT('%', :city, '%')))
    	      AND (:venue IS NULL OR LOWER(e.venue.name) LIKE LOWER(CONCAT('%', :venue, '%')))
    	""")
    	Page<Event> searchEvents(
    	        @Param("city") String city,
    	        @Param("venue") String venue,
    	        Pageable pageable
    	);
}
