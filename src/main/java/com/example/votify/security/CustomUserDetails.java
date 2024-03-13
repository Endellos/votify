package com.example.votify.security;

import com.example.votify.domain.user.Organization;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.User;

import java.util.Collection;

public class CustomUserDetails extends User {
    private final Long userId;

    private final Organization organization;

    public CustomUserDetails(String username, String password,
                             Collection<? extends GrantedAuthority> authorities,
                             Long userId, Organization organization) {
        super(username, password, authorities);
        this.userId = userId;

        this.organization = organization;
    }

    public Long getUserId() {
        return userId;
    }


}
