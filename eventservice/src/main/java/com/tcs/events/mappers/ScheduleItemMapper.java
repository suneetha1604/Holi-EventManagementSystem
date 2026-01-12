package com.tcs.events.mappers;

import com.tcs.events.dto.request.ScheduleItemRequestDTO;
import com.tcs.events.dto.response.ScheduleItemResponseDTO;
import com.tcs.events.entities.Event;
import com.tcs.events.entities.ScheduleItem;

public class ScheduleItemMapper {
	  public static ScheduleItem toEntity(ScheduleItemRequestDTO dto, Event event) {
	        ScheduleItem item = new ScheduleItem();
	        item.setActivityTitle(dto.getActivityTitle());
	        item.setStartTime(dto.getStartTime());
	        item.setEndTime(dto.getEndTime());
	        item.setEvent(event);
	        return item;
	    }

	    public static ScheduleItemResponseDTO toResponse(ScheduleItem item) {
	        ScheduleItemResponseDTO dto = new ScheduleItemResponseDTO();
	        dto.setId(item.getId());
	        dto.setActivityTitle(item.getActivityTitle());
	        dto.setStartTime(item.getStartTime());
	        dto.setEndTime(item.getEndTime());
	        dto.setEventId(item.getEvent().getId());
	        return dto;
	    }
}
