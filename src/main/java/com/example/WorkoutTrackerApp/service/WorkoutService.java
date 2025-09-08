package com.example.WorkoutTrackerApp.service;

import com.example.WorkoutTrackerApp.request.WorkoutModelRequest;
import com.example.WorkoutTrackerApp.response.WorkoutModelResponse;

public interface WorkoutService {

    WorkoutModelResponse createWorkout(WorkoutModelRequest request);

    void deleteById(String workoutId);

    WorkoutModelResponse updateWorkout(String workoutId, WorkoutModelRequest request);

    WorkoutModelResponse getWorkoutById(String workoutId);
}
