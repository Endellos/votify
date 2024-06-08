package com.example.votify.presentation.viewModels;

public class OrganizationViewModel {
    private String name;
    private String description;

    private String organizationType;

    public OrganizationViewModel(String name, String description, String organizationType) {
        this.name = name;
        this.description = description;
        this.organizationType = organizationType;
    }

    public OrganizationViewModel(String name, String description) {
        this.name = name;
        this.description = description;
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

    public String getOrganizationType() {
        return organizationType;
    }

    public void setOrganizationType(String organizationType) {
        this.organizationType = organizationType;
    }
}
