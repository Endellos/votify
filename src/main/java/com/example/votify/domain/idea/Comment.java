package com.example.votify.domain.idea;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Comment {
    @Id
    private Long id;

    private String email;

    private String text;
}
