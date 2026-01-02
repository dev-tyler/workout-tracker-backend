package com.tyler.workout_tracker_backend.repository;

import com.tyler.workout_tracker_backend.model.Workout;
import org.springframework.data.jpa.repository.JpaRepository;

public interface WorkoutRepository extends JpaRepository<Workout, Long> {
}
