package com.example.WorkoutTrackerApp.model;

import jakarta.persistence.*;
import lombok.Data;

import java.util.List;

@Data
@Entity
@Table(name = "Workout")
public class WorkoutEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @Column(name = "workoutID")
    private String workoutId;
    @Column(name = "name")
    private String name;
    @Column(name = "workout_desc")
    private String description;

    @OneToMany(mappedBy = "workout", fetch = FetchType.LAZY,cascade = CascadeType.ALL, orphanRemoval = true)
    private List<ExerciseEntity> exercises;


}
