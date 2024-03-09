package com.example.votify.domain.user;

public enum UserRole {
    ORG_ADMIN("ROLE_ORG_ADMIN"), USER("ROLE_USER");

    private final String code;

    UserRole(String code) {
        this.code = code;
    }

    public String getCode() {
        return code;
    }

}
