package com.example.votify.domain.user;

import com.example.votify.domain.project.Project;
import com.example.votify.domain.session.Installation;
import jakarta.persistence.*;

import java.time.LocalDateTime;
import java.util.List;

/**
 * creating an organization within the Votify application.
 * Includes details such as name, description, type, block status, block expiration time,
 * and associated projects, administrators, facilitators, and installations.
 * organization has an administrator as a user and facilitators as users.
 */
@Entity
public class Organization {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(unique = true)
    private String name;
    private String description;

    @Column(name = "organization_type")
    @Enumerated(EnumType.STRING)
    private OrganizationType organizationType;

    private Boolean isBlocked;
    private LocalDateTime blockExpirationTime;
    @OneToMany(cascade = CascadeType.PERSIST, mappedBy = "organization", orphanRemoval = true)
    private List<Project> projects;

    @OneToOne(mappedBy = "organization", orphanRemoval = true)
    private OrganizationAdministrator organizationAdministrator;

    @OneToMany(mappedBy = "organization", orphanRemoval = true)
    private List<Facilitator> facilitators;

    @OneToMany(orphanRemoval = true, mappedBy = "organization")
    private List<Installation> installations;

    public Organization() {
    }

    public Organization(Long id, String name, String description) {
        this.id = id;
        this.name = name;
        this.description = description;

    }

    public Organization(String name, OrganizationType organizationType) {
        this.name = name;
        this.organizationType = organizationType;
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

    public Boolean getBlockStatus() {
        return isBlocked;
    }

    public void setBlockStatus(Boolean blocked) {
        isBlocked = blocked;
    }

    public OrganizationAdministrator getOrganisationAdministrator() {
        return organizationAdministrator;
    }

    public void setOrganisationAdministrator(OrganizationAdministrator organizationAdministrator) {
        this.organizationAdministrator = organizationAdministrator;
    }

    public OrganizationType getOrganizationType() {
        return organizationType;
    }

    public LocalDateTime getBlockExpirationTime() {
        return blockExpirationTime;
    }

    public List<Facilitator> getFacilitators() {
        return facilitators;
    }

    public void setOrganizationType(OrganizationType organizationType) {
        this.organizationType = organizationType;
    }

    public void setBlockExpirationTime(LocalDateTime blockExpirationTime) {
        this.blockExpirationTime = blockExpirationTime;
    }
}
