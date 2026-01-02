package com.tyler.workout_tracker_backend.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class WorkoutExerciseDTO {

    private Long id;

    @NotNull(message = "Exercise ID is required")
    private Long exerciseId;

    private String exerciseName;

    @Valid
    private List<WorkoutSetDTO> sets;
}
