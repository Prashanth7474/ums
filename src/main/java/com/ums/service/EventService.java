package com.ums.service;

import com.ums.dao.EventDao;
import com.ums.dto.EventRequestDto;
import com.ums.expection.ResourceNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EventService {

    @Autowired
    private EventDao eventDao;

    public EventRequestDto createEvent(EventRequestDto req) {
        return eventDao.saveEvent(req);
    }

    public List<EventRequestDto> getAllEvents() {
        return eventDao.getAllEvents();
    }

    public EventRequestDto getEventById(Long eventId) {
        EventRequestDto existing = eventDao.getEventById(eventId);
        if (existing == null) {
            throw new ResourceNotFoundException("Event with ID " + eventId + " not found");
        }
        return existing;
    }

    public EventRequestDto updateEvent(Long eventId, EventRequestDto updatedData) {
        EventRequestDto existing = eventDao.getEventById(eventId);
        if (existing == null) {
            throw new ResourceNotFoundException("Event with ID " + eventId + " not found");
        }

        existing.setTitle(updatedData.getTitle());
        existing.setDescription(updatedData.getDescription());
        existing.setStartDateTime(updatedData.getStartDateTime());
        existing.setEndDateTime(updatedData.getEndDateTime());
        existing.setLocation(updatedData.getLocation());
        existing.setTargetYears(updatedData.getTargetYears());
        existing.setTargetSections(updatedData.getTargetSections());
        existing.setTargetAudience(updatedData.getTargetAudience());
        existing.setCreatedBy(updatedData.getCreatedBy());
        existing.setCreatedByRole(updatedData.getCreatedByRole());
        existing.setAttachment(updatedData.getAttachment());
        existing.setUpdatedAt(java.time.LocalDateTime.now());
        existing.setDepartmentId(updatedData.getDepartmentId());

        return eventDao.saveEvent(existing);
    }

    public boolean deleteEvent(Long eventId) {
        EventRequestDto existing = eventDao.getEventById(eventId);
        if (existing != null) {
            eventDao.deleteEvent(eventId);
            return true;
        }
        return false;
    }

    public List<EventRequestDto> getEventsByDepartmentId(Integer departmentId) {
        List<EventRequestDto> events = eventDao.getEventsByDepartmentId(departmentId);
        System.out.println("Events for department ID " + departmentId + ": " + events.size());
        return events;
    }

}
