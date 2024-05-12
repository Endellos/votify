package com.example.votify.domain.project;

import com.example.votify.domain.idea.Proposal;
import com.example.votify.domain.user.Organization;
import jakarta.persistence.*;

import java.time.LocalDate;
import java.util.List;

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

    @Enumerated
    private ProjectStatus projectStatus;

    @ManyToOne
    @JoinColumn(name = "organization_id", unique = false, foreignKey = @ForeignKey)
    private Organization organization;

    @OneToMany(mappedBy = "project", orphanRemoval = true)
    private List<Subtheme> subthemes;

    @OneToMany(mappedBy = "project", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Proposal> proposals;

    public Project() {
    }

    public Project(Long id, String name, String description, LocalDate startData, LocalDate deadline, ProjectStatus projectStatus, List<Subtheme> subthemes) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.startData = startData;
        this.deadline = deadline;
        this.projectStatus = projectStatus;
        this.subthemes = subthemes;
    }

    public Project(String name, String description, LocalDate startData, LocalDate deadline, ProjectStatus projectStatus, Organization organization, String imageUrl) {
        this.name = name;
        this.description = description;
        this.startData = startData;
        this.deadline = deadline;
        this.projectStatus = projectStatus;
        this.organization = organization;
        this.imageUrl = imageUrl;
    }

    public Project(String name, String description, LocalDate startData, LocalDate deadline, ProjectStatus projectStatus, Organization organization) {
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

    public List<Proposal> getProposals() {
        return proposals;
    }

    public void setProposals(List<Proposal> proposals) {
        this.proposals = proposals;
    }
}
