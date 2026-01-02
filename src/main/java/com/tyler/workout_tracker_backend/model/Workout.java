package com.tyler.workout_tracker_backend.model;

import com.tyler.workout_tracker_backend.model.enums.ExerciseArea;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * Entity representing a workout session.
 * Tracks the date, area focused, and the list of exercises performed.
 */
@Data
@Entity
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "workouts")
@EntityListeners(AuditingEntityListener.class)
public class Workout {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * The general area of focus for this workout (e.g., PUSH, PULL, LEGS).
     */
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private ExerciseArea area;

    /**
     * The date the workout took place.
     */
    @Column(nullable = false)
    private LocalDate date;

    /**
     * The list of exercises performed in this workout.
     */
    @OneToMany(mappedBy = "workout", cascade = CascadeType.ALL, orphanRemoval = true)
    @Builder.Default
    private List<WorkoutExercise> exercises = new ArrayList<>();

    @CreatedDate
    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @LastModifiedDate
    @Column(nullable = false)
    private LocalDateTime updatedAt;
}
