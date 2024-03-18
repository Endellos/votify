package com.example.votify.domain.user;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity()
@Table(name = "users")
//make it abstract
public abstract class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String firstName;
    private String lastName;

    //    dateOfBirth
    private LocalDateTime dob;
    private String username;
    private String password;

    private Boolean isBlocked;



    private UserRole role;



    public User() {
    }

    public User( String firstName, String lastName, LocalDateTime dob, String username, String password, UserRole role) {

        this.firstName = firstName;
        this.lastName = lastName;
        this.dob = dob;
        this.username = username;
        this.password = password;
        this.role = role;
    }

    public Long getId() {
        return id;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public LocalDateTime getDob() {
        return dob;
    }

    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }

    public Boolean getIsBlocked() {
        return isBlocked;
    }

    public void setIsBlocked(Boolean isBlocked) {
        this.isBlocked = isBlocked;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public void setDob(LocalDateTime dob) {
        this.dob = dob;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public abstract UserRole getRole();

    public abstract Organization getOrganization();

    public void setRole(UserRole role) {
        this.role = role;
    }

    @Override
    public String toString() {
        return "User{" +
                "id=" + id +
                ", firstName='" + firstName + '\'' +
                ", lastName='" + lastName + '\'' +
                ", dob=" + dob +
                ", emailAsUsername='" + username + '\'' +
                ", password='" + password + '\'' +
//                ", address=" + address +
                ", isBlocked=" + isBlocked +
                '}';
    }

}
