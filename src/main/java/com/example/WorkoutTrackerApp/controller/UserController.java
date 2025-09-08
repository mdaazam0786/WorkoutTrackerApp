package com.example.WorkoutTrackerApp.controller;

import com.example.WorkoutTrackerApp.model.UserEntity;
import com.example.WorkoutTrackerApp.request.UserModelRequest;
import com.example.WorkoutTrackerApp.response.UserModelResponse;
import com.example.WorkoutTrackerApp.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/users")
public class UserController {

    @Autowired
    private UserService service;

    @GetMapping("/{userID}")
    public ResponseEntity<UserModelResponse> getUserById(@PathVariable String userID){
        return ResponseEntity.ok(service.getUserById(userID));
    }

    @PostMapping
    public ResponseEntity<UserModelResponse> createUser(@RequestBody UserModelRequest request){
        return ResponseEntity.ok(service.createUser(request));
    }

    @PutMapping
    public ResponseEntity<UserModelResponse> updateUser(@PathVariable String userId, @RequestBody UserModelRequest request){
        return ResponseEntity.ok(service.updateUserById(userId, request));
    }


    @DeleteMapping
    public ResponseEntity<Void> deleteUser(@PathVariable String userID){
        service.deleteUserById(userID);
        return ResponseEntity.noContent().build();
    }

}
