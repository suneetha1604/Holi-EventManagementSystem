package com.tcs.events.services.impl;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.tcs.events.dto.request.ScheduleItemRequestDTO;
import com.tcs.events.dto.response.ScheduleItemResponseDTO;
import com.tcs.events.entities.Event;
import com.tcs.events.entities.ScheduleItem;
import com.tcs.events.exceptions.BusinessException;
import com.tcs.events.exceptions.ResourceNotFoundException;
import com.tcs.events.mappers.ScheduleItemMapper;
import com.tcs.events.repositories.EventRepository;
import com.tcs.events.repositories.ScheduleItemRepository;
import com.tcs.events.services.ScheduleItemService;

@Service
public class ScheduleItemServiceImpl implements ScheduleItemService {

    private final ScheduleItemRepository scheduleRepository;
    private final EventRepository eventRepository;

    public ScheduleItemServiceImpl(ScheduleItemRepository scheduleRepository,
                                   EventRepository eventRepository) {
        this.scheduleRepository = scheduleRepository;
        this.eventRepository = eventRepository;
    }

	@Override
	public ScheduleItemResponseDTO createSchedule(ScheduleItemRequestDTO dto) {

        if (dto.getEndTime().isBefore(dto.getStartTime())) {
            throw new BusinessException("End time must be after start time");
        }
        
        Event event = eventRepository.findById(dto.getEventId())
                .orElseThrow(() ->
                        new ResourceNotFoundException("Event not found with id: " + dto.getEventId()));
        ScheduleItem item = ScheduleItemMapper.toEntity(dto, event);
        ScheduleItem savedItem = scheduleRepository.save(item);

        return ScheduleItemMapper.toResponse(savedItem);
	}

	@Override
	public ScheduleItemResponseDTO updateSchedule(Long scheduleId, ScheduleItemRequestDTO dto) {
		ScheduleItem existing = scheduleRepository.findById(scheduleId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Schedule not found with id: " + scheduleId));

        if (dto.getEndTime().isBefore(dto.getStartTime())) {
            throw new BusinessException("End time must be after start time");
        }

        existing.setActivityTitle(dto.getActivityTitle());
        existing.setStartTime(dto.getStartTime());
        existing.setEndTime(dto.getEndTime());

        ScheduleItem updated = scheduleRepository.save(existing);
        return ScheduleItemMapper.toResponse(updated);
	}

	@Override
	public void deleteSchedule(Long scheduleId) {
        ScheduleItem item = scheduleRepository.findById(scheduleId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Schedule not found with id: " + scheduleId));

        scheduleRepository.delete(item);

	}

	@Override
	public List<ScheduleItemResponseDTO> getSchedulesByEvent(Long eventId) {
        return scheduleRepository.findByEventId(eventId)
                .stream()
                .map(ScheduleItemMapper::toResponse)
                .collect(Collectors.toList());
	}

}
