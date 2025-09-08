package com.example.WorkoutTrackerApp.service;

import com.example.WorkoutTrackerApp.Utils.Utils;
import com.example.WorkoutTrackerApp.model.UserEntity;
import com.example.WorkoutTrackerApp.repository.UserRepository;
import com.example.WorkoutTrackerApp.request.UserModelRequest;
import com.example.WorkoutTrackerApp.response.UserModelResponse;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class UserServiceImpl implements UserService{


    BCryptPasswordEncoder bCryptPasswordEncoder;

    private final UserRepository repository;

    public UserServiceImpl(UserRepository repository, BCryptPasswordEncoder bCryptPasswordEncoder){
        this.repository = repository;
        this.bCryptPasswordEncoder = bCryptPasswordEncoder;
    }

    private UserModelResponse toResponse(UserEntity user) {
        UserModelResponse response = new UserModelResponse();
        response.setUserID(user.getUserId());
        response.setFirstName(user.getFirstName());
        response.setEmail(user.getEmail());
        response.setLastName(user.getLastName());
        return response;
    }


    @Override
    public UserModelResponse getUserById(String userID) {
        UserEntity user = repository.findById(userID)
                .orElseThrow(()-> new UsernameNotFoundException("User not found with id : " + userID) );
        return toResponse(user);
    }

    @Override
    public void deleteUserById(String userID) {
        repository.deleteById(userID);
        return;
    }

    @Override
    public UserModelResponse updateUserById(String userID, UserModelRequest request) {
        UserEntity user = repository.findById(userID).orElseThrow(()-> new UsernameNotFoundException("User not found with id : " + userID) );

        user.setEmail(request.getEmail());
        user.setFirstName(request.getFirstName());
        user.setLastName(request.getLastName());
        user.setPassword(request.getPassword());

        user.setEncryptedPassword(bCryptPasswordEncoder.encode(request.getPassword()));

        UserEntity savedUser = repository.save(user);

        return toResponse(savedUser);
    }

    @Override
    public UserModelResponse createUser(UserModelRequest request) {
        UserEntity user = new UserEntity();
        user.setUserId(Utils.generateID());
        user.setEmail(request.getEmail());
        user.setFirstName(request.getFirstName());
        user.setLastName(request.getLastName());
        user.setPassword(request.getPassword());

        user.setEncryptedPassword(bCryptPasswordEncoder.encode(request.getPassword()));

        UserEntity savedUser = repository.save(user);

        return toResponse(savedUser);
    }

    @Override
    public UserModelResponse findUserDetailsByEmail(String email) {
        UserEntity user = repository.findByEmail(email);

        if (user == null) throw new UsernameNotFoundException(email);

        return toResponse(user);
    }

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        UserEntity user = repository.findByEmail(email);

        if (user == null) throw new UsernameNotFoundException(email);
        return new User(
                user.getEmail(),
                user.getEncryptedPassword(),
                true,
                true,
                true,
                true,
                new ArrayList<>()
        );
    }
}
