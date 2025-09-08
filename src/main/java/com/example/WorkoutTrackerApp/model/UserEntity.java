package com.example.WorkoutTrackerApp.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Size;
import lombok.Data;
import org.hibernate.annotations.CollectionId;

@Data
@Entity
@Table(name = "Users")
public class UserEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @Column(name = "userID")
    @JsonProperty("userId")
    private String userId;
    @Column(name = "firstName", nullable = false, length = 50)
    private String firstName;
    @Column(name = "lastName", nullable = false, length = 50)
    private String lastName;
    @Column(nullable = false)
    @Email(message = "Please enter valid email address")
    private String email;
    @Column(nullable = false)
    @Size(min = 8, max = 16, message = "Password must be greater 8 characters long and less than 16 characters")
    private String password;
    @Column(name = "encryptedPassword")
    private String encryptedPassword;

}
