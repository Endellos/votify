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

//    cascade all. when an org is deleted all its projects are deleted too
    @OneToMany(cascade = CascadeType.ALL)
    private List<Project> projects;

    private OrganizationType organizationType;

    public Organization() {
    }

    public Organization(Long id, String name, String description, List<Project> projects) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.projects = projects;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public List<Project> getProjects() {
        return projects;
    }

    public void setProjects(List<Project> projects) {
        this.projects = projects;
    }
}
