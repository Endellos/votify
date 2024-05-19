package com.example.votify.presentation.dtos.organizationsDTOs;
import com.example.votify.domain.user.OrganizationType;
import java.time.LocalDateTime;

public class OrganizationDTO {

    private Long id;
    private String name;
    private String description;
    private OrganizationType organizationType;
    private Boolean isBlocked;
    private LocalDateTime blockExpirationTime;

    public OrganizationDTO() {
    }

    public OrganizationDTO(Long id, String name, String description,
                           OrganizationType organizationType,
                           Boolean isBlocked, LocalDateTime blockExpirationTime) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.organizationType = organizationType;
        this.isBlocked = isBlocked;
        this.blockExpirationTime = blockExpirationTime;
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

    public OrganizationType getOrganizationType() {
        return organizationType;
    }

    public void setOrganizationType(OrganizationType organizationType) {
        this.organizationType = organizationType;
    }

    public Boolean getIsBlocked() {
        return isBlocked;
    }

    public void setIsBlocked(Boolean isBlocked) {
        this.isBlocked = isBlocked;
    }

    public LocalDateTime getBlockExpirationTime() {
        return blockExpirationTime;
    }

    public void setBlockExpirationTime(LocalDateTime blockExpirationTime) {
        this.blockExpirationTime = blockExpirationTime;
    }
}
