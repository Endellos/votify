package com.example.votify.domain.project;

import jakarta.persistence.*;

import java.time.LocalDateTime;
import java.util.List;

@Entity
public class Project {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String description;
    private LocalDateTime startData;

    private LocalDateTime deadline;
    private ProjectStatus projectStatus;



    @OneToMany
    private List<Theme> themes;



}
