package com.example.WorkoutTrackerApp.request;

import lombok.Data;

@Data
public class ExerciseModelRequest {
    private String name;
    private String category;
    private String muscleGroup;
}
