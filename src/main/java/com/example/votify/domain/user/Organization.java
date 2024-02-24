package com.example.votify.domain.user;


//import com.example.domain.ValueObjects.Address;
import com.example.votify.domain.project.Project;
import jakarta.persistence.*;

import java.util.List;

@Entity
public class Organization {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private String description;

    @OneToMany
    private List<Project> projects;

    public Organization() {
    }
}
