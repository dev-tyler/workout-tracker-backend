package com.tyler.workout_tracker_backend.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

/**
 * Entity representing an exercise performed during a specific workout session.
 * It links a Workout to a generic Exercise and contains a list of sets
 * performed.
 */
@Data
@Entity
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "workout_exercises")
public class WorkoutExercise {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * The workout session this exercise belongs to.
     */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "workout_id", nullable = false)
    private Workout workout;

    /**
     * The specific exercise being performed (e.g., Bench Press).
     */
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "exercise_id", nullable = false)
    private Exercise exercise;

    /**
     * The list of sets performed for this exercise.
     */
    @ElementCollection(fetch = FetchType.EAGER)
    @CollectionTable(name = "workout_exercise_sets", joinColumns = @JoinColumn(name = "workout_exercise_id"))
    @Builder.Default
    private List<WorkoutSet> sets = new ArrayList<>();
}
