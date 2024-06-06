package com.example.votify.domain.user;

import jakarta.persistence.*;

import java.time.LocalDateTime;
/**
 * mkaes a token used for authentication or authorization.
 * Includes details such as the token string, associated facilitator ID, and expiration timestamp.
 */
@Entity
public class Token {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String token;

    @Column(name = "facilitator_id", nullable = false)
    private Long facilitatorId;

    @Column(nullable = false)
    private LocalDateTime expirationTimestamp;

    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }

    public Long getFacilitatorId() {
        return facilitatorId;
    }

    public void setFacilitatorId(Long facilitatorId) {
        this.facilitatorId = facilitatorId;
    }

    public LocalDateTime getExpirationTimestamp() {
        return expirationTimestamp;
    }

    public void setExpirationTimestamp(LocalDateTime expirationTimestamp) {
        this.expirationTimestamp = expirationTimestamp;
    }
}
