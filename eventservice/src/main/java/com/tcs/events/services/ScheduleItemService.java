package com.tcs.events.services;

import java.util.List;

import com.tcs.events.dto.request.ScheduleItemRequestDTO;
import com.tcs.events.dto.response.ScheduleItemResponseDTO;

public interface ScheduleItemService {
    ScheduleItemResponseDTO createSchedule(ScheduleItemRequestDTO dto);
    ScheduleItemResponseDTO updateSchedule(Long scheduleId, ScheduleItemRequestDTO dto);

    void deleteSchedule(Long scheduleId);

    List<ScheduleItemResponseDTO> getSchedulesByEvent(Long eventId);
}
