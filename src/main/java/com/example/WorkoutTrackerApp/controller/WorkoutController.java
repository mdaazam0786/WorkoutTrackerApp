package com.example.WorkoutTrackerApp.controller;

import com.example.WorkoutTrackerApp.model.WorkoutEntity;
import com.example.WorkoutTrackerApp.request.WorkoutModelRequest;
import com.example.WorkoutTrackerApp.response.WorkoutModelResponse;
import com.example.WorkoutTrackerApp.service.WorkoutService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/workout")
public class WorkoutController {

    @Autowired
    private WorkoutService service;

    @PostMapping
    public ResponseEntity<WorkoutModelResponse> createWorkout(@RequestBody WorkoutModelRequest request){
        return ResponseEntity.ok(service.createWorkout(request));
    }

    @PutMapping
    public ResponseEntity<WorkoutModelResponse> updateWorkout(@PathVariable String workoutId, @RequestBody WorkoutModelRequest request){
        return ResponseEntity.ok(service.updateWorkout(workoutId, request));
    }

    @GetMapping("/{workoutId}")
    public ResponseEntity<WorkoutModelResponse> getWorkoutById(@PathVariable String workoutID){
        return ResponseEntity.ok(service.getWorkoutById(workoutID));
    }
}
