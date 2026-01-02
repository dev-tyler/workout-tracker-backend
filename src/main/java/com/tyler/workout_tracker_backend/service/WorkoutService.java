package com.tyler.workout_tracker_backend.service;

import com.tyler.workout_tracker_backend.dto.WorkoutDTO;
import com.tyler.workout_tracker_backend.dto.WorkoutExerciseDTO;
import com.tyler.workout_tracker_backend.dto.WorkoutSetDTO;
import com.tyler.workout_tracker_backend.model.Exercise;
import com.tyler.workout_tracker_backend.model.Workout;
import com.tyler.workout_tracker_backend.model.WorkoutExercise;
import com.tyler.workout_tracker_backend.model.WorkoutSet;
import com.tyler.workout_tracker_backend.repository.ExerciseRepository;
import com.tyler.workout_tracker_backend.repository.WorkoutRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class WorkoutService {

    private final WorkoutRepository workoutRepository;
    private final ExerciseRepository exerciseRepository;

    @Transactional
    public WorkoutDTO createWorkout(WorkoutDTO workoutDTO) {
        Workout workout = new Workout();
        workout.setArea(workoutDTO.getArea());
        workout.setDate(workoutDTO.getDate());

        List<WorkoutExercise> workoutExercises = mapToWorkoutExercises(workoutDTO.getExercises(), workout);
        workout.setExercises(workoutExercises);

        Workout savedWorkout = workoutRepository.save(workout);
        return mapToDTO(savedWorkout);
    }

    public List<WorkoutDTO> getAllWorkouts() {
        return workoutRepository.findAll().stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    public WorkoutDTO getWorkoutById(Long id) {
        Workout workout = workoutRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Workout not found with id: " + id));
        return mapToDTO(workout);
    }

    @Transactional
    public WorkoutDTO updateWorkout(Long id, WorkoutDTO workoutDTO) {
        Workout workout = workoutRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Workout not found with id: " + id));

        workout.setArea(workoutDTO.getArea());
        workout.setDate(workoutDTO.getDate());

        // Clear existing exercises and add new ones (CascadeType.ALL + orphanRemoval
        // handles deletion)
        workout.getExercises().clear();
        List<WorkoutExercise> newExercises = mapToWorkoutExercises(workoutDTO.getExercises(), workout);
        workout.getExercises().addAll(newExercises);

        Workout updatedWorkout = workoutRepository.save(workout);
        return mapToDTO(updatedWorkout);
    }

    public void deleteWorkout(Long id) {
        if (!workoutRepository.existsById(id)) {
            throw new EntityNotFoundException("Workout not found with id: " + id);
        }
        workoutRepository.deleteById(id);
    }

    private List<WorkoutExercise> mapToWorkoutExercises(List<WorkoutExerciseDTO> dtos, Workout workout) {
        if (dtos == null)
            return List.of();

        return dtos.stream().map(dto -> {
            Exercise exercise = exerciseRepository.findById(dto.getExerciseId())
                    .orElseThrow(
                            () -> new EntityNotFoundException("Exercise not found with id: " + dto.getExerciseId()));

            WorkoutExercise workoutExercise = WorkoutExercise.builder()
                    .workout(workout)
                    .exercise(exercise)
                    .build();

            List<WorkoutSet> sets = dto.getSets().stream().map(setDto -> WorkoutSet.builder()
                    .reps(setDto.getReps())
                    .weight(setDto.getWeight())
                    .isWarmup(setDto.isWarmup())
                    .build()).collect(Collectors.toList());

            workoutExercise.setSets(sets);
            return workoutExercise;
        }).collect(Collectors.toList());
    }

    private WorkoutDTO mapToDTO(Workout workout) {
        List<WorkoutExerciseDTO> exerciseDTOs = workout.getExercises().stream().map(we -> WorkoutExerciseDTO.builder()
                .id(we.getId())
                .exerciseId(we.getExercise().getId())
                .exerciseName(we.getExercise().getName())
                .sets(we.getSets().stream().map(set -> WorkoutSetDTO.builder()
                        .reps(set.getReps())
                        .weight(set.getWeight())
                        .isWarmup(set.isWarmup())
                        .build()).collect(Collectors.toList()))
                .build()).collect(Collectors.toList());

        return WorkoutDTO.builder()
                .id(workout.getId())
                .area(workout.getArea())
                .date(workout.getDate())
                .exercises(exerciseDTOs)
                .build();
    }
}
