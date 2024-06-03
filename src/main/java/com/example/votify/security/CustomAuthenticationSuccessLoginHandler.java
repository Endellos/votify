package com.example.votify.security;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.web.authentication.AuthenticationSuccessHandler;
import java.io.IOException;

public class CustomAuthenticationSuccessLoginHandler implements AuthenticationSuccessHandler {
    @Override
    public void onAuthenticationSuccess(HttpServletRequest request,
                                        HttpServletResponse response,
                                        Authentication authentication) throws IOException, ServletException {

        for (GrantedAuthority auth : authentication.getAuthorities()) {
            switch (auth.getAuthority()) {
                case "ROLE_ORG_ADMIN" , "ROLE_FACILITATOR" -> {
                    String organizationId = "";
                    if (authentication.getPrincipal() instanceof CustomUser) {
                        organizationId = String.valueOf(((CustomUser) authentication.getPrincipal()).
                                getOrganizationId());
                    }
                    // TODO: We should change this part when we have organization page present
                    response.sendRedirect("/organization");
                    return;
                }
                case "ROLE_PLATFORM_ADMIN" -> {
                    response.sendRedirect("/organization/all-organizations");
                    return;
                }
            }
        }


    }
}
