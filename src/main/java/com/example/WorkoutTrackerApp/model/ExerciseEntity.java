package com.example.WorkoutTrackerApp.model;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "Exercises")
public class ExerciseEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @Column(name = "exerciseID")
    private String exerciseID;
    @Column(name = "name", nullable = false, unique = true)
    private String name;
    @Column(name = "category")
    private String category;
    @Column(name = "muscleGroup")
    private String muscleGroup;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "workout_id")
    private WorkoutEntity workout;

}
