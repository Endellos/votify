package com.example.votify.domain.project;

import com.example.votify.domain.user.Organization;
import jakarta.persistence.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Objects;

@Entity
public class Project {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String description;
    private LocalDateTime startData;

    private LocalDateTime deadline;

    @Enumerated
    private ProjectStatus projectStatus;

    @ManyToOne
    @JoinColumn(name = "organization_id")
    private Organization organization;

    @OneToMany
    private List<Theme> themes;

    public Organization getOrganization() {
        return organization;
    }

    public void setOrganization(Organization organization) {
        this.organization = organization;
    }

    public Project() {
    }


    public Project(Long id, String name, String description,
                   LocalDateTime startData, LocalDateTime deadline,
                   ProjectStatus projectStatus, Organization organization, List<Theme> themes) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.startData = startData;
        this.deadline = deadline;
        this.projectStatus = projectStatus;
        this.organization = organization;
        this.themes = themes;
    }

    public Project(String name, String description, LocalDateTime startData,
                   LocalDateTime deadline, ProjectStatus projectStatus,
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

    public LocalDateTime getStartData() {
        return startData;
    }

    public void setStartData(LocalDateTime startData) {
        this.startData = startData;
    }

    public LocalDateTime getDeadline() {
        return deadline;
    }

    public void setDeadline(LocalDateTime deadline) {
        this.deadline = deadline;
    }

    public ProjectStatus getProjectStatus() {
        return projectStatus;
    }

    public void setProjectStatus(ProjectStatus projectStatus) {
        this.projectStatus = projectStatus;
    }

    public List<Theme> getThemes() {
        return themes;
    }

    public void setThemes(List<Theme> themes) {
        this.themes = themes;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Project project)) return false;
        return Objects.equals(getId(), project.getId());
    }

    @Override
    public int hashCode() {
        return Objects.hash(getId());
    }

    @Override
    public String toString() {
        return "Project{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", description='" + description + '\'' +
                ", startData=" + startData +
                ", deadline=" + deadline +
                ", projectStatus=" + projectStatus +
                ", organization=" + organization +
                ", themes=" + themes +
                '}';
    }

    public void addTheme(Theme theme) {
        themes.add(theme);
    }

    public void removeTheme(Theme theme) {
        themes.remove(theme);
    }


}

