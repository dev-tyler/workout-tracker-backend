package com.tyler.workout_tracker_backend.service;

import com.tyler.workout_tracker_backend.dto.ExerciseDTO;
import com.tyler.workout_tracker_backend.model.Exercise;
import com.tyler.workout_tracker_backend.repository.ExerciseRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ExerciseService {

    private final ExerciseRepository exerciseRepository;

    public ExerciseDTO createExercise(ExerciseDTO dto) {
        Exercise exercise = mapToEntity(dto);
        Exercise savedExercise = exerciseRepository.save(exercise);
        return mapToDTO(savedExercise);
    }

    public List<ExerciseDTO> getAllExercises() {
        return exerciseRepository.findAll().stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    public ExerciseDTO getExerciseById(Long id) {
        Exercise exercise = exerciseRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Exercise not found with id: " + id));
        return mapToDTO(exercise);
    }

    public ExerciseDTO updateExercise(Long id, ExerciseDTO dto) {
        Exercise exercise = exerciseRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Exercise not found with id: " + id));

        exercise.setName(dto.getName());
        exercise.setArea(dto.getArea());
        exercise.setType(dto.getType());
        exercise.setMusclesWorked(dto.getMusclesWorked());
        exercise.setEquipment(dto.getEquipment());
        exercise.setLink(dto.getLink());

        Exercise updatedExercise = exerciseRepository.save(exercise);
        return mapToDTO(updatedExercise);
    }

    public void deleteExercise(Long id) {
        if (!exerciseRepository.existsById(id)) {
            throw new EntityNotFoundException("Exercise not found with id: " + id);
        }
        exerciseRepository.deleteById(id);
    }

    private Exercise mapToEntity(ExerciseDTO dto) {
        return Exercise.builder()
                .name(dto.getName())
                .area(dto.getArea())
                .type(dto.getType())
                .musclesWorked(dto.getMusclesWorked())
                .equipment(dto.getEquipment())
                .link(dto.getLink())
                .build();
    }

    private ExerciseDTO mapToDTO(Exercise exercise) {
        return ExerciseDTO.builder()
                .id(exercise.getId())
                .name(exercise.getName())
                .area(exercise.getArea())
                .type(exercise.getType())
                .musclesWorked(exercise.getMusclesWorked())
                .equipment(exercise.getEquipment())
                .link(exercise.getLink())
                .build();
    }
}
