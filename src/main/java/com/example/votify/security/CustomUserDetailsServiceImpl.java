package com.example.votify.security;

import com.example.votify.domain.user.UserRole;
import com.example.votify.exceptions.UserBlockedException;
import com.example.votify.persistance.UserRepository;
import com.example.votify.service.contracts.UserService;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;

@Service
public class CustomUserDetailsServiceImpl implements UserDetailsService {
    private final UserService userService;
    private final UserRepository userRepository;


    public CustomUserDetailsServiceImpl(UserService userService, UserRepository userRepository) {
        this.userService = userService;
        this.userRepository = userRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String username)
            throws UsernameNotFoundException {

        final var applicationUser = userService.getUserByUserName(username);
        if (applicationUser != null) {

            if (applicationUser.getBlocked()) {
                // Checking if the Organization blockExpirationTime is passed or not
                if (applicationUser.getBlockExpirationTime().isAfter(LocalDateTime.now())) {
                    // Here if in case block is not expired, yet then I'll throw an exception with a msg showing to the user he is blocked
                    LocalDateTime expirationTime = applicationUser.getBlockExpirationTime();
                    throw new UserBlockedException(String.format("You are Blocked until %s", expirationTime.format(DateTimeFormatter.ofPattern("yyyy/MM/dd hh:mm a"))));
                } else {
                    // Here if in case block is expired then I'll unblock the user and the organization then he can sign In again normally
                    applicationUser.setBlocked(false);
                    applicationUser.setBlockExpirationTime(null);
                    userRepository.save(applicationUser);
                }
            }


            var authorities = new ArrayList<SimpleGrantedAuthority>();

            authorities.add(
                    new SimpleGrantedAuthority(applicationUser.getRole().getRoleCodeAsString())
            );
            if (applicationUser.getRole() == UserRole.PLATFORM_ADMIN) {
                return new CustomUser(
                        applicationUser.getUsername(),
                        applicationUser.getPassword(),
                        authorities,
                        applicationUser.getId(),
                        null
                );
            }
            else {
            return new CustomUser(
                    applicationUser.getUsername(),
                    applicationUser.getPassword(),
                    authorities,
                    applicationUser.getId(),
                    applicationUser.getOrganization().getId()
            );}
        }
        throw new UsernameNotFoundException("User '" + username + "' doesn't exist");
    }
}
