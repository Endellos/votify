package com.example.votify.security;

import com.example.votify.exceptions.LoginUrlAuthenticationFailureHandler;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.web.AuthenticationEntryPoint;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.www.BasicAuthenticationFilter;
import org.springframework.security.web.csrf.*;
import org.springframework.util.StringUtils;
import org.springframework.web.filter.OncePerRequestFilter;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import java.io.IOException;
import java.util.function.Supplier;

import static org.springframework.security.web.util.matcher.AntPathRequestMatcher.antMatcher;

@Configuration
@EnableWebSecurity
public class WebSecurityConfig {

    //    TODO: fix the security configuration urls
    @Bean
    SecurityFilterChain filterChain(final HttpSecurity http) throws Exception {
        http.authorizeHttpRequests(auth -> {
            auth.requestMatchers("/").permitAll()
                    .requestMatchers(
                            antMatcher("/register"),
                            antMatcher("/set-password"),
                            antMatcher("/api/answers/create/**"),
                            antMatcher("/api/interaction-session/**"),
                            antMatcher("/api/proposals/contact-info"),
                            antMatcher("/proposal/add"),
                            antMatcher("/api/proposals/**")
                    ).permitAll()
                    .requestMatchers(
                            antMatcher("/css/**/**"),
                            antMatcher("/js/**"),
                            antMatcher("/webjars/**"),
                            antMatcher("/assets/*.mp4"),
                            antMatcher("/assets/*.svg"),
                            // TODO: Delete these 2 antMatchers later
                            antMatcher("/assets/*.fbx"),
                            antMatcher("/assets/*.hdr"),
                            antMatcher("/assets/*.gif")
//                            for now, we are allowing all requests to the api
//                            ,antMatcher("/api/**")
//                           , antMatcher("/api/answers/create/multiple-choice")
                    ).permitAll()
                    .requestMatchers(
                            antMatcher("/{projectId}/create-flows"),
                            antMatcher("/{projectId}/{flowId}/add-questions"),
                            antMatcher("/organization/statistics"),
                            antMatcher("/organization/facilitators"),
                            antMatcher("/projects/create"),
                            antMatcher("/proposal/subtheme/**"),
                            antMatcher("/{projectId}/create-subtheme"),
                            antMatcher("/api/flow/export"),
                            antMatcher("/api/flow/export/download/**"),
                            antMatcher("/api/{projectId}/flows"),
                            antMatcher(HttpMethod.DELETE,"/api/installation/{installationId}"),
                            antMatcher("/api/installation/{installationId}/flows/{flowId}"),
                            antMatcher("/api/installation/{installationId}/flows/{flowId}"),
                            antMatcher("/api/organizations/facilitator"),
                            antMatcher("/api/projects/{projectId}"),
                            antMatcher(HttpMethod.POST, "/api/{id}/subtheme"),
                            antMatcher(HttpMethod.PATCH, "/api/organizations")
                    ).hasRole("ORG_ADMIN")
                    .requestMatchers((antMatcher(HttpMethod.DELETE, "/api/organizations/**")),
                            antMatcher("/organization/all-organizations/**")).hasRole("PLATFORM_ADMIN")
                    .anyRequest().authenticated();
        });


        http.csrf((csrf) -> csrf
                        .csrfTokenRepository(CookieCsrfTokenRepository.withHttpOnlyFalse())
                        .csrfTokenRequestHandler(new SpaCsrfTokenRequestHandler())
                )
                .addFilterAfter(new CsrfCookieFilter(), BasicAuthenticationFilter.class);
//


        // Configuring form-based login with a custom login page
        http.formLogin(formLogin -> formLogin
                .loginPage("/login")
                .successHandler(new CustomAuthenticationSuccessLoginHandler())
                .failureHandler(new LoginUrlAuthenticationFailureHandler())
                .permitAll());


        http.formLogin(formLogin -> formLogin.loginPage("/organisation-login").permitAll());

        http.exceptionHandling(handling -> {
            handling.authenticationEntryPoint(new AuthenticationEntryPoint() {

                @Override
                public void commence(HttpServletRequest request, HttpServletResponse response,
                                     AuthenticationException authException) throws IOException {
                    if (request.getRequestURI().startsWith("/api")) {
                        response.setStatus(HttpStatus.UNAUTHORIZED.value());
                    } else {
                        response.sendRedirect("/login");
                    }
                }
            });
        });
        return http.build();
    }


    @Bean
    public BCryptPasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

//    @Bean
//    public WebMvcConfigurer corsConfigurer() {
//
//        return new WebMvcConfigurer() {
//            @Override
//            public void addCorsMappings(CorsRegistry registry) {
//                registry.addMapping("/api/**")
//                        .allowedOrigins("http://localhost:8080");
//            }
//        };


    final class SpaCsrfTokenRequestHandler extends CsrfTokenRequestAttributeHandler {
        private final CsrfTokenRequestHandler delegate = new XorCsrfTokenRequestAttributeHandler();

        @Override
        public void handle(HttpServletRequest request, HttpServletResponse response, Supplier<CsrfToken> csrfToken) {
            /*
             * Always use XorCsrfTokenRequestAttributeHandler to provide BREACH protection of
             * the CsrfToken when it is rendered in the response body.
             */
            this.delegate.handle(request, response, csrfToken);
        }

        @Override
        public String resolveCsrfTokenValue(HttpServletRequest request, CsrfToken csrfToken) {
            /*
             * If the request contains a request header, use CsrfTokenRequestAttributeHandler
             * to resolve the CsrfToken. This applies when a single-page application includes
             * the header value automatically, which was obtained via a cookie containing the
             * raw CsrfToken.
             */
            if (StringUtils.hasText(request.getHeader(csrfToken.getHeaderName()))) {
                return super.resolveCsrfTokenValue(request, csrfToken);
            }
            /*
             * In all other cases (e.g. if the request contains a request parameter), use
             * XorCsrfTokenRequestAttributeHandler to resolve the CsrfToken. This applies
             * when a server-side rendered form includes the _csrf request parameter as a
             * hidden input.
             */
            return this.delegate.resolveCsrfTokenValue(request, csrfToken);
        }
    }

    private static final class CsrfCookieFilter extends OncePerRequestFilter {

        @Override
        protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
                throws ServletException, IOException {
            CsrfToken csrfToken = (CsrfToken) request.getAttribute("_csrf");
            // Render the token value to a cookie by causing the deferred token to be loaded
            csrfToken.getToken();

            filterChain.doFilter(request, response);
        }

    }
}




