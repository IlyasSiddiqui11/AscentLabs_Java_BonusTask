package com.ascentlabs.campusevents;

import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/events")
public class CampusEventController {
    private final CampusEventService eventService;

    public CampusEventController(CampusEventService eventService) {
        this.eventService = eventService;
    }

    @PostMapping
    public ResponseEntity<CampusEvent> create(@Valid @RequestBody CreateEventRequest request) {
        CampusEvent event = eventService.create(request);
        return ResponseEntity.created(URI.create("/api/events/" + event.id())).body(event);
    }

    @GetMapping
    public List<CampusEvent> findAll() {
        return eventService.findAll();
    }

    @PostMapping("/{eventId}/registrations")
    public CampusEvent register(
            @PathVariable long eventId,
            @Valid @RequestBody RegisterRequest request) {
        return eventService.register(eventId, request);
    }
}
