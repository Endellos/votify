package com.example.votify.domain.user;
//import com.example.votify.domain.ValueObjects.Address;
import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
public class User {

    @Id
    private Long id;
    private String firstName;
    private String lastName;

//    dateOfBirth
    private LocalDateTime dob;
    private String emailAsUsername;
    private String password;

    private Boolean isBlocked;

//    TODO:add role for
public User() {}

    public User(String firstName, String lastName, LocalDateTime dob, String emailAsUsername, String password,

Boolean isBlocked) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.dob = dob;
        this.emailAsUsername = emailAsUsername;
        this.password = password;

        this.isBlocked = isBlocked;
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
    public String getEmailAsUsername() {
        return emailAsUsername;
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

    public void setEmailAsUsername(String emailAsUsername) {
        this.emailAsUsername = emailAsUsername;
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
    @Override
    public String toString() {
        return "User{" +
                "id=" + id +
                ", firstName='" + firstName + '\'' +
                ", lastName='" + lastName + '\'' +
                ", dob=" + dob +
                ", emailAsUsername='" + emailAsUsername + '\'' +
                ", password='" + password + '\'' +
//                ", address=" + address +
                ", isBlocked=" + isBlocked +
                '}';
    }

}
