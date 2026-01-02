package com.tyler.workout_tracker_backend.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.tyler.workout_tracker_backend.dto.WorkoutDTO;
import com.tyler.workout_tracker_backend.dto.WorkoutExerciseDTO;
import com.tyler.workout_tracker_backend.dto.WorkoutSetDTO;
import com.tyler.workout_tracker_backend.model.Exercise;
import com.tyler.workout_tracker_backend.model.Workout;
import com.tyler.workout_tracker_backend.model.enums.Equipment;
import com.tyler.workout_tracker_backend.model.enums.ExerciseArea;
import com.tyler.workout_tracker_backend.model.enums.ExerciseType;
import com.tyler.workout_tracker_backend.repository.ExerciseRepository;
import com.tyler.workout_tracker_backend.repository.WorkoutRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDate;
import java.util.Collections;
import java.util.List;

import static org.hamcrest.Matchers.hasSize;
import static org.hamcrest.Matchers.is;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
public class WorkoutControllerIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private WorkoutRepository workoutRepository;

    @Autowired
    private ExerciseRepository exerciseRepository;

    @Autowired
    private ObjectMapper objectMapper;

    private Exercise exercise;

    @BeforeEach
    void setUp() {
        workoutRepository.deleteAll();
        exerciseRepository.deleteAll();

        exercise = exerciseRepository.save(Exercise.builder()
                .name("Bench Press")
                .area(ExerciseArea.PUSH)
                .type(ExerciseType.COMPOUND)
                .musclesWorked("Chest, Triceps, Shoulders")
                .equipment(Equipment.BARBELL)
                .createdAt(java.time.LocalDateTime.now())
                .updatedAt(java.time.LocalDateTime.now())
                .build());
    }

    @Test
    void createWorkout_ShouldCreateAndReturnWorkout() throws Exception {
        WorkoutSetDTO setDTO = WorkoutSetDTO.builder()
                .reps(10)
                .weight(100.0)
                .isWarmup(false)
                .build();

        WorkoutExerciseDTO exerciseDTO = WorkoutExerciseDTO.builder()
                .exerciseId(exercise.getId())
                .sets(List.of(setDTO))
                .build();

        WorkoutDTO workoutDTO = WorkoutDTO.builder()
                .area(ExerciseArea.PUSH)
                .date(LocalDate.now())
                .exercises(List.of(exerciseDTO))
                .build();

        mockMvc.perform(post("/api/workouts")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(workoutDTO)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.area", is("PUSH")))
                .andExpect(jsonPath("$.exercises", hasSize(1)))
                .andExpect(jsonPath("$.exercises[0].exerciseName", is("Bench Press")))
                .andExpect(jsonPath("$.exercises[0].sets", hasSize(1)));
    }

    @Test
    void getAllWorkouts_ShouldReturnListOfWorkouts() throws Exception {
        createTestWorkout();

        mockMvc.perform(get("/api/workouts"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(1)));
    }

    @Test
    void getWorkoutById_ShouldReturnWorkout() throws Exception {
        Workout savedWorkout = createTestWorkout();

        mockMvc.perform(get("/api/workouts/" + savedWorkout.getId()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id", is(savedWorkout.getId().intValue())));
    }

    @Test
    void updateWorkout_ShouldUpdateAndReturnWorkout() throws Exception {
        Workout savedWorkout = createTestWorkout();

        WorkoutDTO updateDTO = WorkoutDTO.builder()
                .area(ExerciseArea.PULL)
                .date(LocalDate.now().plusDays(1))
                .exercises(Collections.emptyList())
                .build();

        mockMvc.perform(put("/api/workouts/" + savedWorkout.getId())
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(updateDTO)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.area", is("PULL")));
    }

    @Test
    void deleteWorkout_ShouldDeleteWorkout() throws Exception {
        Workout savedWorkout = createTestWorkout();

        mockMvc.perform(delete("/api/workouts/" + savedWorkout.getId()))
                .andExpect(status().isNoContent());

        mockMvc.perform(get("/api/workouts/" + savedWorkout.getId()))
                .andExpect(status().isNotFound());
    }

    private Workout createTestWorkout() {
        return workoutRepository.save(Workout.builder()
                .area(ExerciseArea.PUSH)
                .date(LocalDate.now())
                .createdAt(java.time.LocalDateTime.now())
                .updatedAt(java.time.LocalDateTime.now())
                .build());
    }
}
