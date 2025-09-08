package com.example.WorkoutTrackerApp.repository;

import com.example.WorkoutTrackerApp.model.ExerciseEntity;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ExerciseRepository extends JpaRepository<ExerciseEntity, String> {

    @Transactional
    void deleteByName(String name);
}
