package com.tyler.workout_tracker_backend.dto;

import com.tyler.workout_tracker_backend.model.enums.ExerciseArea;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class WorkoutDTO {

    private Long id;

    @NotNull(message = "Area is required")
    private ExerciseArea area;

    @NotNull(message = "Date is required")
    private LocalDate date;

    @Valid
    private List<WorkoutExerciseDTO> exercises;
}
