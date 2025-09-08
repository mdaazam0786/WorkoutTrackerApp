package com.example.WorkoutTrackerApp.request;

import lombok.Data;

@Data
public class LoginRequestModel {
    private String email;
    private String password;
}
