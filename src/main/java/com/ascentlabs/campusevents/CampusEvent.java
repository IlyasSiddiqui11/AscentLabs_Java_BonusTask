package com.ascentlabs.campusevents;

import java.time.LocalDate;
import java.util.List;

public record CampusEvent(
        long id,
        String title,
        String description,
        String location,
        LocalDate date,
        List<String> attendees) {
    public CampusEvent {
        attendees = List.copyOf(attendees);
    }
}
