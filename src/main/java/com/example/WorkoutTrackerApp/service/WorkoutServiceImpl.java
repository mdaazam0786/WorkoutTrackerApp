package com.example.WorkoutTrackerApp.service;

import com.example.WorkoutTrackerApp.Utils.Utils;
import com.example.WorkoutTrackerApp.model.ExerciseEntity;
import com.example.WorkoutTrackerApp.model.UserEntity;
import com.example.WorkoutTrackerApp.model.WorkoutEntity;
import com.example.WorkoutTrackerApp.repository.ExerciseRepository;
import com.example.WorkoutTrackerApp.repository.WorkoutRepository;
import com.example.WorkoutTrackerApp.request.ExerciseModelRequest;
import com.example.WorkoutTrackerApp.request.WorkoutModelRequest;
import com.example.WorkoutTrackerApp.response.ExerciseModelResponse;
import com.example.WorkoutTrackerApp.response.WorkoutModelResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class WorkoutServiceImpl implements WorkoutService{

    private final WorkoutRepository repository;
    private final ExerciseRepository exerciseRepository;

    public WorkoutServiceImpl(WorkoutRepository repository, ExerciseRepository exerciseRepository){
        this.repository = repository;
        this.exerciseRepository = exerciseRepository;
    }

    private WorkoutModelResponse toResponse(WorkoutEntity workout){
        WorkoutModelResponse response = new WorkoutModelResponse();
        response.setWorkoutId(workout.getWorkoutId());
        response.setName(workout.getName());
        response.setDescription(workout.getDescription());
        List<ExerciseModelResponse> exerciseResponses = workout.getExercises().stream()
                .map(this::toExerciseResponse)
                .collect(Collectors.toList());

        response.setExercises(exerciseResponses);
        return response;
    }

    private ExerciseModelResponse toExerciseResponse(ExerciseEntity exerciseEntity) {
        ExerciseModelResponse exerciseResponse = new ExerciseModelResponse();
        exerciseResponse.setExerciseId(exerciseEntity.getExerciseID());
        exerciseResponse.setName(exerciseEntity.getName());
        exerciseResponse.setCategory(exerciseEntity.getCategory());
        exerciseResponse.setMuscleGroup(exerciseEntity.getMuscleGroup());
        return exerciseResponse;
    }

    @Override
    public WorkoutModelResponse createWorkout(WorkoutModelRequest request) {
        WorkoutEntity workout = new WorkoutEntity();
        workout.setWorkoutId(Utils.generateID());
        workout.setName(request.getName());
        workout.setDescription(request.getDescription());
        List<ExerciseModelRequest> exerciseModelRequests = request.getExercises();

        List<ExerciseEntity> exercises = new ArrayList<>();

        if (exerciseModelRequests != null) {
            for (ExerciseModelRequest exerciseModelRequest : exerciseModelRequests) {
                ExerciseEntity exerciseEntity = new ExerciseEntity();
                exerciseEntity.setExerciseID(Utils.generateID());
                exerciseEntity.setName(exerciseModelRequest.getName());
                exerciseEntity.setCategory(exerciseModelRequest.getCategory());
                exerciseEntity.setMuscleGroup(exerciseModelRequest.getMuscleGroup());
                exerciseEntity.setWorkout(workout);
                exercises.add(exerciseEntity);
            }
        }

        workout.setExercises(exercises);

        WorkoutEntity savedWorkout = repository.save(workout);
        return toResponse(savedWorkout);
    }

    @Override
    public void deleteById(String exerciseId) {
        repository.deleteById(exerciseId);

    }

    @Override
    public WorkoutModelResponse updateWorkout(String workoutId, WorkoutModelRequest request) {
        return null;
    }

    @Override
    public WorkoutModelResponse getWorkoutById(String workoutId) {
        WorkoutEntity workout = repository.findById(workoutId).orElseThrow(()-> new UsernameNotFoundException("Workout not found with id : " + workoutId));
        return toResponse(workout);
    }
}
