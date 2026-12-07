package com.ascentlabs.campusevents;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;

public record CreateEventRequest(
        @NotBlank String title,
        @NotBlank String description,
        @NotBlank String location,
        @NotNull LocalDate date) {
}
