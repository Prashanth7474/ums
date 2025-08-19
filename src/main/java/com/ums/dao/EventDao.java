package com.ums.dao;

import com.ums.dto.EventRequestDto;

import java.util.List;

public interface EventDao {
    EventRequestDto saveEvent(EventRequestDto event);

    List<EventRequestDto> getAllEvents();

    EventRequestDto getEventById(Long eventId);

    void deleteEvent(Long eventId);

    List<EventRequestDto> getEventsByDepartmentId(Integer departmentId);
}
