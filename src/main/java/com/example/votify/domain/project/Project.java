package com.example.votify.domain.project;

import com.example.votify.domain.user.Organization;
import jakarta.persistence.*;

import java.time.LocalDate;
import java.util.List;

/**
 * The Project class represents a project entity in the Votify application.
 * It includes attributes such as the project's name, description, start date,
 * deadline, image URL, and project status. The class also establishes relationships
 * with other entities, including an organization and a list of subthemes associated
 * with the project. It uses JPA annotations to map these attributes to corresponding
 * database columns and relationships, allowing for ORM .
 */

@Entity
public class Project {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String description;
    private LocalDate startData;

    private LocalDate deadline;

    @Column(columnDefinition = "TEXT")
    private String imageUrl;

    @Enumerated(EnumType.STRING)
    private ProjectStatus projectStatus;

    @ManyToOne
    @JoinColumn(name = "organization_id", unique = false, foreignKey = @ForeignKey)
    private Organization organization;

    @OneToMany(mappedBy = "project", orphanRemoval = true)
    private List<Subtheme> subthemes;

    public Project() {
    }

    public Project(Long id,
                   String name,
                   String description,
                   LocalDate startData,
                   LocalDate deadline,
                   ProjectStatus projectStatus,
                   List<Subtheme> subthemes) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.startData = startData;
        this.deadline = deadline;
        this.projectStatus = projectStatus;
        this.subthemes = subthemes;
    }

    public Project(String name,
                   String description,
                   LocalDate startData,
                   LocalDate deadline,
                   ProjectStatus projectStatus,
                   Organization organization,
                   String imageUrl) {
        this.name = name;
        this.description = description;
        this.startData = startData;
        this.deadline = deadline;
        this.projectStatus = projectStatus;
        this.organization = organization;
        this.imageUrl = imageUrl;
    }

    public Project(String name,
                   String description,
                   LocalDate startData,
                   LocalDate deadline,
                   ProjectStatus projectStatus,
                   Organization organization) {
        this.name = name;
        this.description = description;
        this.startData = startData;
        this.deadline = deadline;
        this.projectStatus = projectStatus;
        this.organization = organization;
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

    public LocalDate getStartData() {
        return startData;
    }

    public void setStartData(LocalDate startData) {
        this.startData = startData;
    }

    public LocalDate getDeadline() {
        return deadline;
    }

    public void setDeadline(LocalDate deadline) {
        this.deadline = deadline;
    }

    public String getImageUrl() {
        return imageUrl;
    }

    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }

    public ProjectStatus getProjectStatus() {
        return projectStatus;
    }

    public void setProjectStatus(ProjectStatus projectStatus) {
        this.projectStatus = projectStatus;
    }

    public Organization getOrganization() {
        return organization;
    }

    public void setOrganization(Organization organization) {
        this.organization = organization;
    }

    public List<Subtheme> getSubthemes() {
        return subthemes;
    }

    public void setSubthemes(List<Subtheme> subthemes) {
        this.subthemes = subthemes;
    }

}
