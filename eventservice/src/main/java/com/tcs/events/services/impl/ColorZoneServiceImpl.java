package com.tcs.events.services.impl;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.tcs.events.dto.request.ColorZoneRequestDTO;
import com.tcs.events.dto.response.ColorZoneResponseDTO;
import com.tcs.events.entities.ColorZone;
import com.tcs.events.entities.Event;
import com.tcs.events.exceptions.BusinessException;
import com.tcs.events.exceptions.ResourceNotFoundException;
import com.tcs.events.mappers.ColorZoneMapper;
import com.tcs.events.repositories.ColorZoneRepository;
import com.tcs.events.repositories.EventRepository;
import com.tcs.events.services.ColorZoneService;

@Service
public class ColorZoneServiceImpl implements ColorZoneService {

	private final ColorZoneRepository zoneRepository;
	private final EventRepository eventRepository;

	public ColorZoneServiceImpl(ColorZoneRepository zoneRepository, EventRepository eventRepository) {
		this.zoneRepository = zoneRepository;
		this.eventRepository = eventRepository;
	}

	@Override
	public ColorZoneResponseDTO createZone(ColorZoneRequestDTO dto) {

		Event event = eventRepository.findById(dto.getEventId())
				.orElseThrow(() -> new ResourceNotFoundException("Event not found with id: " + dto.getEventId()));
		if (zoneRepository.existsByZoneNameAndEventId(dto.getZoneName(), dto.getEventId())) {
			throw new BusinessException("Zone already exists in this event");
		}
		
		
//		if (dto.getCapacity() > event.getRemainingCapacity()) {
//			throw new BusinessException("Zone capacity exceeds event remaining capacity");
//		}

		
		
		// Calculate total allocated capacity
		int allocatedCapacity = event.getColorZones().stream().mapToInt(ColorZone::getCapacity).sum();

		int newTotal = allocatedCapacity + dto.getCapacity();

		if (newTotal > event.getTotalCapacity()) {
			throw new BusinessException(
					"Total zone capacity cannot exceed event capacity (" + event.getTotalCapacity() + ")");
		}
		
		if (dto.getPrice() <= 0) {
		    throw new BusinessException("Zone price must be greater than zero");
		}


		ColorZone zone = ColorZoneMapper.toEntity(dto, event);
		ColorZone savedZone = zoneRepository.save(zone);

		return ColorZoneMapper.toResponse(savedZone);
	}

	@Override
	public List<ColorZoneResponseDTO> getZonesByEvent(Long eventId) {
		return zoneRepository.findByEventId(eventId)
				.stream()
				.map(ColorZoneMapper::toResponse)
				.collect(Collectors.toList());
	}

	@Override
	public ColorZoneResponseDTO updateZone(Long zoneId, ColorZoneRequestDTO dto) {
		Event event = eventRepository.findById(dto.getEventId())
				.orElseThrow(() -> new ResourceNotFoundException("Event not found with id: " + dto.getEventId()));

		ColorZone zone = zoneRepository.findById(zoneId)
				.orElseThrow(() -> new ResourceNotFoundException("Zone not found with id: " + zoneId));

		if (!zone.getZoneName().equalsIgnoreCase(dto.getZoneName())) {
			boolean exists = zoneRepository.existsByZoneNameAndEventId(dto.getZoneName(), zone.getEvent().getId());
			if (exists) {
				throw new BusinessException("Zone name already exists in this event");
			}
		}
		if (dto.getCapacity() < (zone.getCapacity() - zone.getRemainingCapacity())) {
			throw new BusinessException("New capacity cannot be less than booked tickets");
		}
		// Calculate total capacity excluding current zone
		int otherZonesCapacity = event.getColorZones().stream().filter(z -> !z.getId().equals(zoneId))
				.mapToInt(ColorZone::getCapacity).sum();

		int newTotal = otherZonesCapacity + dto.getCapacity();

		if (newTotal > event.getTotalCapacity()) {
			throw new BusinessException(
					"Total zone capacity cannot exceed event capacity (" + event.getTotalCapacity() + ")");
		}
		
		//booked tickets exists can't change price
		
		if ((zone.getCapacity() - zone.getRemainingCapacity()) > 0 && !dto.getPrice().equals(zone.getPrice())) {
		    throw new BusinessException("Cannot change price after bookings exist");
		}


		zone.setZoneName(dto.getZoneName());
		zone.setCapacity(dto.getCapacity());
		zone.setRemainingCapacity(dto.getCapacity() - (zone.getCapacity() - zone.getRemainingCapacity()));
		ColorZone updatedZone = zoneRepository.save(zone);
		return ColorZoneMapper.toResponse(updatedZone);
	}

	@Override
	public void deleteZone(Long zoneId) {
		ColorZone zone = zoneRepository.findById(zoneId)
				.orElseThrow(() -> new ResourceNotFoundException("Zone not found with id: " + zoneId));

		int booked = zone.getCapacity() - zone.getRemainingCapacity();

		if (booked > 0) {
			throw new BusinessException("Cannot delete zone with active bookings");
		}
		zoneRepository.delete(zone);

	}

}
