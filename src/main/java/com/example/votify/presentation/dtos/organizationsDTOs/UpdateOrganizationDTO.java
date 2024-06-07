package com.example.votify.presentation.dtos.organizationsDTOs;

import com.example.votify.domain.user.OrganizationType;

public class UpdateOrganizationDTO {
    private String description;
    private String orgType;

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getOrgType() {
        return orgType;
    }

    public void setOrgType(String orgType) {
        this.orgType = orgType;
    }

    @Override
    public String toString() {
        return "UpdateOrganizationDTO{" +
                "description='" + description + '\'' +
                ", orgType='" + orgType + '\'' +
                '}';
    }
}

