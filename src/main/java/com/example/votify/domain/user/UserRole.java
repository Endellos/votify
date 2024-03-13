package com.example.votify.domain.user;

public enum UserRole {
    ORG_ADMIN("ROLE_ORG_ADMIN"), FACILITATOR("ROLE_FACILITATOR"), PLATFORM_ADMIN("ROLE_PLATFORM_ADMIN");

    private final String code;

    UserRole(String code) {
        this.code = code;
    }

    public String getCode() {
        return code;
    }

}
