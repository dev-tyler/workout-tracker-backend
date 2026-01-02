package com.tyler.workout_tracker_backend.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.tyler.workout_tracker_backend.dto.ExerciseDTO;
import com.tyler.workout_tracker_backend.model.enums.Equipment;
import com.tyler.workout_tracker_backend.model.enums.ExerciseArea;
import com.tyler.workout_tracker_backend.model.enums.ExerciseType;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.ResultActions;

import static org.hamcrest.Matchers.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
public class ExerciseControllerIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void createExercise_ReturnsCreated() throws Exception {
        ExerciseDTO exerciseDTO = ExerciseDTO.builder()
                .name("Squat")
                .area(ExerciseArea.LEGS)
                .type(ExerciseType.COMPOUND)
                .musclesWorked("Quads, Glutes")
                .equipment(Equipment.BARBELL)
                .link("http://example.com/squat")
                .build();

        ResultActions result = mockMvc.perform(post("/api/exercises")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(exerciseDTO)));

        result.andExpect(status().isCreated())
                .andExpect(jsonPath("$.name", is("Squat")))
                .andExpect(jsonPath("$.id", notNullValue()));
    }

    @Test
    void getAllExercises_ReturnsList() throws Exception {
        // Ensure at least one exists (or reliance on DB state reset, which H2
        // create-drop handles per context usually but strictly per test method requires
        // DirtiesContext or transaction rollback)
        // SpringBootTest rolls back transactions by default for @Test

        ExerciseDTO exerciseDTO = ExerciseDTO.builder()
                .name("Deadlift")
                .area(ExerciseArea.PULL)
                .type(ExerciseType.COMPOUND)
                .musclesWorked("Back, Hamstrings")
                .equipment(Equipment.BARBELL)
                .build();

        mockMvc.perform(post("/api/exercises")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(exerciseDTO)))
                .andExpect(status().isCreated());

        mockMvc.perform(get("/api/exercises"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(greaterThanOrEqualTo(1))));
    }

    @Test
    void validationError_ReturnsBadRequest() throws Exception {
        ExerciseDTO invalidDTO = ExerciseDTO.builder()
                .name("") // Invalid
                .area(null) // Invalid
                .build();

        mockMvc.perform(post("/api/exercises")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(invalidDTO)))
                .andExpect(status().isBadRequest());
    }
}
