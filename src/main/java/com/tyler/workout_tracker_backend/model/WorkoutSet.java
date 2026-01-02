package com.tyler.workout_tracker_backend.model;

import jakarta.persistence.Embeddable;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Embeddable class representing a set within an exercise of a workout.
 * Contains details about the specific performance of a set.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Embeddable
public class WorkoutSet {

    /**
     * Number of repetitions performed in this set.
     */
    private Integer reps;

    /**
     * Weight used for this set.
     */
    private Double weight;

    /**
     * Flag indicating if this set was a warm-up set.
     */
    private boolean isWarmup;
}
