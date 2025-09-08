package com.example.WorkoutTrackerApp.response;

import com.example.WorkoutTrackerApp.model.ExerciseEntity;
import com.example.WorkoutTrackerApp.model.UserEntity;
import com.example.WorkoutTrackerApp.model.WorkoutEntity;
import lombok.Data;

import java.util.List;

@Data
public class WorkoutModelResponse {
    private String workoutId;
    private String name;
    private String description;
    private List<ExerciseModelResponse> exercises;
}
