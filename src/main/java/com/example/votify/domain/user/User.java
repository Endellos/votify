package com.example.votify.domain.user;

import jakarta.persistence.*;

import java.time.LocalDateTime;
/**
 * this is the super class for user entities.
 * 3 types of user are inheriting this class: Facilitator, PlatformAdmin, and OrganizationAdmin.
 * it includes common details such as first name, last name, email, password, and block status.
 *
 */

@Entity
@Table(name = "users")
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
@DiscriminatorColumn(name = "dtype", discriminatorType = DiscriminatorType.STRING)

public abstract class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "first_name")
    private String firstName;
    @Column(name = "last_name")
    private String lastName;
    @Column(name = "username", unique = true)
    private String username;
    @Column(name = "password")
    private String password;
    @Column(name = "is_blocked")
    private Boolean isBlocked;

    @Column(name = "block_expiration_time")
    private LocalDateTime blockExpirationTime;

    @Column(name = "role")
    @Enumerated(EnumType.STRING)
    private UserRole role;


    public User() {
    }


    public User(String firstName, String lastName, String username,
                String password, LocalDateTime blockExpirationTime, Boolean isBlocked, UserRole role) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.username = username;
        this.password = password;
        this.isBlocked = isBlocked;
        this.blockExpirationTime = blockExpirationTime;
        this.role = role;
    }

    public User(String firstName, String lastName, String email, String password) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.username = email;
        this.password = password;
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

    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }

    public Boolean getBlockStatus() {
        return isBlocked;
    }

    public void setBlockStatus(Boolean isBlocked) {
        this.isBlocked = isBlocked;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public void setUsername(String username) {
        this.username = username;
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

    public Boolean getBlocked() {
        return isBlocked;
    }

    public void setBlocked(Boolean blocked) {
        isBlocked = blocked;
    }


    public LocalDateTime getBlockExpirationTime() {
        return blockExpirationTime;
    }

    public void setBlockExpirationTime(LocalDateTime blockExpirationTime) {
        this.blockExpirationTime = blockExpirationTime;
    }

    @Override
    public String toString() {
        return "User{" +
                "id=" + id +
                ", firstName='" + firstName + '\'' +
                ", lastName='" + lastName + '\'' +
                ", emailAsUsername='" + username + '\'' +
                ", password='" + password + '\'' +
                ", isBlocked=" + isBlocked +
                '}';
    }


}
