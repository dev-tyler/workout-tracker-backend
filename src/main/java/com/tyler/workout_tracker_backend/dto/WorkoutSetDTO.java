package com.tyler.workout_tracker_backend.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class WorkoutSetDTO {

    @Positive(message = "Reps must be positive")
    private Integer reps;

    @Positive(message = "Weight must be positive")
    private Double weight;

    private boolean isWarmup;
}
