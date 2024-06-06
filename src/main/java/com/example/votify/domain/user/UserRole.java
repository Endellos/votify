package com.example.votify.domain.user;

/**
 * Enumeration representing different user roles within the Votify application.
 */
public enum UserRole {

    /**
     * Role for organization administrators.
     */
    ORG_ADMIN("ROLE_ORG_ADMIN"),

    /**
     * Role for facilitators.
     */
    FACILITATOR("ROLE_FACILITATOR"),

    /**
     * Role for platform administrators.this is the super admin
     */
    PLATFORM_ADMIN("ROLE_PLATFORM_ADMIN");

    /**
     * The role code as a string.
     */
    private final String roleCodeAsString;

    /**
     * Constructor to initialize the enum with the role code.
     *
     * @param roleCodeAsString the role code as a string
     */
    UserRole(String roleCodeAsString) {
        this.roleCodeAsString = roleCodeAsString;
    }

    /**
     * Gets the role as a string.
     *
     * @return the role  as a string
     */
    public String getRoleCodeAsString() {
        return roleCodeAsString;
    }

}
