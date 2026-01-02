package com.tyler.workout_tracker_backend.dto;

import com.tyler.workout_tracker_backend.model.enums.Equipment;
import com.tyler.workout_tracker_backend.model.enums.ExerciseArea;
import com.tyler.workout_tracker_backend.model.enums.ExerciseType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ExerciseDTO {

    private Long id;

    @NotBlank(message = "Name is required")
    private String name;

    @NotNull(message = "Area is required")
    private ExerciseArea area;

    @NotNull(message = "Type is required")
    private ExerciseType type;

    @NotBlank(message = "Muscles worked cannot be empty")
    private String musclesWorked;

    @NotNull(message = "Equipment is required")
    private Equipment equipment;

    private String link;
}
