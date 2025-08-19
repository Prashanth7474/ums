package com.ums.controller;

import com.ums.dto.EventRequestDto;
import com.ums.dto.EventResponseDto;
import com.ums.service.EventService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/events")
public class EventController {

    @Autowired
    private EventService eventService;

    @PostMapping
    public EventResponseDto createEvent(@Valid @RequestBody EventRequestDto req) {
        eventService.createEvent(req);
        EventResponseDto res = new EventResponseDto();
        res.setMessage("Event created successfully");
        res.setStatus("success");
        return res;
    }

    @GetMapping
    public List<EventRequestDto> getAllEvents() {
        return eventService.getAllEvents();
    }

    @GetMapping("/{eventId}")
    public EventRequestDto getEventById(@PathVariable Long eventId) {
        return eventService.getEventById(eventId);
    }

    @PutMapping("/{eventId}")
    public EventResponseDto updateEvent(@PathVariable Long eventId, @Valid @RequestBody EventRequestDto req) {
        eventService.updateEvent(eventId, req);
        EventResponseDto res = new EventResponseDto();
        res.setMessage("Event updated successfully");
        res.setStatus("success");
        return res;
    }

    @DeleteMapping("/{eventId}")
    public EventResponseDto deleteEvent(@PathVariable Long eventId) {
        boolean deleted = eventService.deleteEvent(eventId);
        EventResponseDto res = new EventResponseDto();
        res.setMessage(deleted ? "Event deleted successfully" : "Event not found");
        res.setStatus(deleted ? "success" : "error");
        return res;
    }

    @GetMapping("/department/{departmentId}")
    public List<EventRequestDto> getEventsByDepartment(@PathVariable Integer departmentId) {
        return eventService.getEventsByDepartmentId(departmentId);
    }
}
