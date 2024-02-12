package com.example.votify.domain.entities;
import com.example.votify.domain.ValueObjects.Address;
import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String firstName;
    private String lastName;
    private LocalDateTime dob;
    private String email;
    private String username;
    private String password;
    @Embedded
    private Address address;
public User() {
    }

}
