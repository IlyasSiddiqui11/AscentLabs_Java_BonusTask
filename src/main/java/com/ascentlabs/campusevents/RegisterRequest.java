package com.ascentlabs.campusevents;

import jakarta.validation.constraints.NotBlank;

public record RegisterRequest(@NotBlank String name) {
}
