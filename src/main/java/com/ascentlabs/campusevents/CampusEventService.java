package com.ascentlabs.campusevents;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Service
public class CampusEventService {
    private final Map<Long, CampusEvent> events = new LinkedHashMap<>();
    private long nextId = 1;

    public synchronized CampusEvent create(CreateEventRequest request) {
        CampusEvent event = new CampusEvent(
                nextId++,
                request.title().trim(),
                request.description().trim(),
                request.location().trim(),
                request.date(),
                List.of());
        events.put(event.id(), event);
        return event;
    }

    public synchronized List<CampusEvent> findAll() {
        return new ArrayList<>(events.values());
    }

    public synchronized CampusEvent register(long eventId, RegisterRequest request) {
        CampusEvent event = events.get(eventId);
        if (event == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Event not found");
        }

        String attendee = request.name().trim();
        boolean alreadyRegistered = event.attendees().stream()
                .anyMatch(existing -> existing.equalsIgnoreCase(attendee));
        if (alreadyRegistered) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT, "Attendee is already registered for this event");
        }

        List<String> attendees = new ArrayList<>(event.attendees());
        attendees.add(attendee);
        CampusEvent updatedEvent = new CampusEvent(
                event.id(),
                event.title(),
                event.description(),
                event.location(),
                event.date(),
                attendees);
        events.put(eventId, updatedEvent);
        return updatedEvent;
    }
}
