package com.example.WorkoutTrackerApp.service;

import com.example.WorkoutTrackerApp.request.ExerciseModelRequest;
import com.example.WorkoutTrackerApp.response.ExerciseModelResponse;

import java.util.List;

public interface ExerciseService {

    ExerciseModelResponse getExerciseById(String exerciseId);

    void deleteById(String exerciseId);

    List<ExerciseModelResponse> getAllExercises();

    ExerciseModelResponse createExercise(ExerciseModelRequest request);

}
