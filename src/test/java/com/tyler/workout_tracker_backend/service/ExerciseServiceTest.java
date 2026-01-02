package com.tyler.workout_tracker_backend.service;

import com.tyler.workout_tracker_backend.dto.ExerciseDTO;
import com.tyler.workout_tracker_backend.model.Exercise;
import com.tyler.workout_tracker_backend.model.enums.Equipment;
import com.tyler.workout_tracker_backend.model.enums.ExerciseArea;
import com.tyler.workout_tracker_backend.model.enums.ExerciseType;
import com.tyler.workout_tracker_backend.repository.ExerciseRepository;
import jakarta.persistence.EntityNotFoundException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ExerciseServiceTest {

    @Mock
    private ExerciseRepository exerciseRepository;

    @InjectMocks
    private ExerciseService exerciseService;

    private Exercise exercise;
    private ExerciseDTO exerciseDTO;

    @BeforeEach
    void setUp() {
        exercise = Exercise.builder()
                .id(1L)
                .name("Bench Press")
                .area(ExerciseArea.PUSH)
                .type(ExerciseType.COMPOUND)
                .musclesWorked("Chest, Triceps")
                .equipment(Equipment.BARBELL)
                .link("http://example.com/bench")
                .build();

        exerciseDTO = ExerciseDTO.builder()
                .name("Bench Press")
                .area(ExerciseArea.PUSH)
                .type(ExerciseType.COMPOUND)
                .musclesWorked("Chest, Triceps")
                .equipment(Equipment.BARBELL)
                .link("http://example.com/bench")
                .build();
    }

    @Test
    void createExercise_Success() {
        when(exerciseRepository.save(any(Exercise.class))).thenReturn(exercise);

        ExerciseDTO result = exerciseService.createExercise(exerciseDTO);

        assertNotNull(result);
        assertEquals(exercise.getId(), result.getId());
        assertEquals(exercise.getName(), result.getName());
        verify(exerciseRepository, times(1)).save(any(Exercise.class));
    }

    @Test
    void getAllExercises_Success() {
        when(exerciseRepository.findAll()).thenReturn(List.of(exercise));

        List<ExerciseDTO> result = exerciseService.getAllExercises();

        assertNotNull(result);
        assertEquals(1, result.size());
        assertEquals(exercise.getName(), result.get(0).getName());
    }

    @Test
    void getExerciseById_Success() {
        when(exerciseRepository.findById(1L)).thenReturn(Optional.of(exercise));

        ExerciseDTO result = exerciseService.getExerciseById(1L);

        assertNotNull(result);
        assertEquals(exercise.getName(), result.getName());
    }

    @Test
    void getExerciseById_NotFound() {
        when(exerciseRepository.findById(1L)).thenReturn(Optional.empty());

        assertThrows(EntityNotFoundException.class, () -> exerciseService.getExerciseById(1L));
    }

    @Test
    void updateExercise_Success() {
        when(exerciseRepository.findById(1L)).thenReturn(Optional.of(exercise));
        when(exerciseRepository.save(any(Exercise.class))).thenReturn(exercise);

        ExerciseDTO updateDTO = ExerciseDTO.builder()
                .name("Incline Bench")
                .area(ExerciseArea.PUSH)
                .type(ExerciseType.COMPOUND)
                .musclesWorked("Upper Chest")
                .equipment(Equipment.BARBELL)
                .build();

        ExerciseDTO result = exerciseService.updateExercise(1L, updateDTO);

        assertNotNull(result);
        assertEquals(exercise.getId(), result.getId());
        // In a real scenario the mock should return the updated entity, but here we
        // just verify the call
        verify(exerciseRepository, times(1)).save(any(Exercise.class));
    }

    @Test
    void deleteExercise_Success() {
        when(exerciseRepository.existsById(1L)).thenReturn(true);

        exerciseService.deleteExercise(1L);

        verify(exerciseRepository, times(1)).deleteById(1L);
    }

    @Test
    void deleteExercise_NotFound() {
        when(exerciseRepository.existsById(1L)).thenReturn(false);

        assertThrows(EntityNotFoundException.class, () -> exerciseService.deleteExercise(1L));
    }
}
