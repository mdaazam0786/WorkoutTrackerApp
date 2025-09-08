package com.example.WorkoutTrackerApp.response;

import lombok.Data;

@Data
public class ExerciseModelResponse {
    private String exerciseId;
    private String name;
    private String category;
    private String muscleGroup;
}
