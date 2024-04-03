package com.example.votify.domain.user;

public enum UserRole {
    ORG_ADMIN("ROLE_ORG_ADMIN"),
    FACILITATOR("ROLE_FACILITATOR"),
    PLATFORM_ADMIN("ROLE_PLATFORM_ADMIN");

    private final String roleCodeAsString;

    UserRole(String roleCodeAsString) {
        this.roleCodeAsString = roleCodeAsString;
    }

    public String getRoleCodeAsString() {
        return roleCodeAsString;
    }

}
