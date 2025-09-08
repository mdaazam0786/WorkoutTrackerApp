package com.example.WorkoutTrackerApp.repository;

import com.example.WorkoutTrackerApp.model.WorkoutEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface WorkoutRepository extends JpaRepository<WorkoutEntity, String> {
}
