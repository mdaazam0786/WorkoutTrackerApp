package com.example.WorkoutTrackerApp.service;

import com.example.WorkoutTrackerApp.Utils.Utils;
import com.example.WorkoutTrackerApp.model.ExerciseEntity;
import com.example.WorkoutTrackerApp.repository.ExerciseRepository;
import com.example.WorkoutTrackerApp.request.ExerciseModelRequest;
import com.example.WorkoutTrackerApp.response.ExerciseModelResponse;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ExerciseServiceImpl implements ExerciseService{

    private final ExerciseRepository repository;

    public ExerciseServiceImpl(ExerciseRepository repository){
        this.repository = repository;
    }
    private ExerciseModelResponse toResponse(ExerciseEntity exerciseEntity) {
        ExerciseModelResponse response = new ExerciseModelResponse();
        response.setExerciseId(exerciseEntity.getExerciseID());
        response.setName(exerciseEntity.getName());
        response.setCategory(exerciseEntity.getCategory());
        response.setMuscleGroup(exerciseEntity.getMuscleGroup());
        return response;
    }

    @Override
    public ExerciseModelResponse getExerciseById(String exerciseId) {
        ExerciseEntity exercise = repository.findById(exerciseId).orElseThrow(()->new UsernameNotFoundException("Exercise not found with id : " + exerciseId));
        return toResponse(exercise);
    }

    @Override
    public void deleteById(String exerciseId) {
        repository.deleteById(exerciseId);
    }

    @Override
    public List<ExerciseModelResponse> getAllExercises() {
        return repository.findAll()
                .stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    public ExerciseModelResponse createExercise(ExerciseModelRequest request) {
        ExerciseEntity exercise = new ExerciseEntity();
        exercise.setExerciseID(Utils.generateID());
        exercise.setName(request.getName());
        exercise.setCategory(request.getCategory());
        exercise.setMuscleGroup(request.getMuscleGroup());

        ExerciseEntity savedExercise = repository.save(exercise);
        return toResponse(savedExercise);
    }
}
