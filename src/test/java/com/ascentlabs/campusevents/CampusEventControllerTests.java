package com.ascentlabs.campusevents;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.hamcrest.Matchers.hasSize;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.header;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class CampusEventControllerTests {
    @Autowired
    private MockMvc mockMvc;

    @Test
    void createsListsAndRegistersForAnEvent() throws Exception {
        mockMvc.perform(post("/api/events")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                  "title": "Campus Welcome Night",
                                  "description": "Food and games for new students",
                                  "location": "Student Center",
                                  "date": "2026-12-15"
                                }
                                """))
                .andExpect(status().isCreated())
                .andExpect(header().string("Location", "/api/events/1"))
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.attendees", hasSize(0)));

        mockMvc.perform(post("/api/events/1/registrations")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"name": "Ava Patel"}
                                """))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.attendees[0]").value("Ava Patel"));

        mockMvc.perform(get("/api/events"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(1)))
                .andExpect(jsonPath("$[0].title").value("Campus Welcome Night"))
                .andExpect(jsonPath("$[0].attendees[0]").value("Ava Patel"));

        mockMvc.perform(post("/api/events/1/registrations")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"name": "ava patel"}
                                """))
                .andExpect(status().isConflict());

        mockMvc.perform(post("/api/events/999/registrations")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"name": "Sam Student"}
                                """))
                .andExpect(status().isNotFound());
    }

    @Test
    void rejectsAnEventWithMissingRequiredFields() throws Exception {
        mockMvc.perform(post("/api/events")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"title": "Incomplete event"}
                                """))
                .andExpect(status().isBadRequest());
    }
}
