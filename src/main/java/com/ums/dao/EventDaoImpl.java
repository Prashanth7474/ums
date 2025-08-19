package com.ums.dao;

import com.ums.dto.EventRequestDto;
import com.ums.repository.EventRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public class EventDaoImpl implements EventDao {

    @Autowired
    private EventRepository eventRepository;

    @Override
    public EventRequestDto saveEvent(EventRequestDto event) {
        if (event.getEventId() == null) {
            event.setCreatedAt(LocalDateTime.now());
        }
        event.setUpdatedAt(LocalDateTime.now());
        return eventRepository.save(event);
    }

    @Override
    public List<EventRequestDto> getAllEvents() {
        return eventRepository.findAll();
    }

    @Override
    public EventRequestDto getEventById(Long eventId) {
        return eventRepository.findById(eventId).orElse(null);
    }

    @Override
    public void deleteEvent(Long eventId) {
        eventRepository.deleteById(eventId);
    }

    @Override
    public List<EventRequestDto> getEventsByDepartmentId(Integer departmentId) {
        return eventRepository.findByDepartmentId(departmentId);
    }
}
