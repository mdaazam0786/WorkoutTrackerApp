package com.example.WorkoutTrackerApp.controller;

import com.example.WorkoutTrackerApp.request.ExerciseModelRequest;
import com.example.WorkoutTrackerApp.response.ExerciseModelResponse;
import com.example.WorkoutTrackerApp.service.ExerciseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/exercises")
public class ExerciseController {

    @Autowired
    private ExerciseService service;

    @PostMapping
    public ResponseEntity<ExerciseModelResponse> createExercise(@RequestBody ExerciseModelRequest request){
        return ResponseEntity.ok(service.createExercise(request));
    }

    @GetMapping("/{exerciseId}")
    public ResponseEntity<ExerciseModelResponse> getExerciseById(@PathVariable String exerciseId){
        return ResponseEntity.ok(service.getExerciseById(exerciseId));
    }

    @GetMapping
    public ResponseEntity<List<ExerciseModelResponse>> getAllExercises(){
        return ResponseEntity.ok(service.getAllExercises());
    }

    @DeleteMapping
    public ResponseEntity<Void> deleteExerciseById(@PathVariable String exerciseId){
        service.deleteById(exerciseId);
        return ResponseEntity.noContent().build();

    }
}
