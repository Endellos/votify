package com.example.votify.exceptions;

import com.example.votify.exceptions.UserBlockedException;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.web.authentication.SimpleUrlAuthenticationFailureHandler;

import java.io.IOException;

public class LoginUrlAuthenticationFailureHandler extends SimpleUrlAuthenticationFailureHandler {
    @Override
    public void onAuthenticationFailure(HttpServletRequest request, HttpServletResponse response, AuthenticationException exception) throws IOException, ServletException {
        Throwable cause = exception.getCause();
        if (cause instanceof UserBlockedException) {
            request.getSession().setAttribute("blockedMsg", cause.getMessage());
            getRedirectStrategy().sendRedirect(request, response, "/login");
        } else {
            super.onAuthenticationFailure(request, response, exception);
        }
    }

}
