package com.example.WorkoutTrackerApp.request;

import lombok.Data;

import java.util.List;

@Data
public class WorkoutModelRequest {
    private String name;
    private String description;
    private List<ExerciseModelRequest> exercises;
}
