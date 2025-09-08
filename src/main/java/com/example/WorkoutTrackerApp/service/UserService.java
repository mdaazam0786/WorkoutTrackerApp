package com.example.WorkoutTrackerApp.service;

import com.example.WorkoutTrackerApp.model.UserEntity;
import com.example.WorkoutTrackerApp.request.UserModelRequest;
import com.example.WorkoutTrackerApp.response.UserModelResponse;
import org.springframework.security.core.userdetails.UserDetailsService;

import java.util.List;

public interface UserService extends UserDetailsService {

    UserModelResponse getUserById(String userID);

    void deleteUserById(String userID);

    UserModelResponse updateUserById(String userID, UserModelRequest request);

    UserModelResponse createUser(UserModelRequest request);

    UserModelResponse findUserDetailsByEmail(String email);
}
