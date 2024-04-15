//package com.example.votify.security;
//
//
//import com.example.votify.exceptions.UserBlockedException;
//import com.example.votify.persistance.UserRepository;
//import com.example.votify.service.contracts.UserService;
//import org.springframework.boot.autoconfigure.web.format.DateTimeFormatters;
//import org.springframework.format.annotation.DateTimeFormat;
//import org.springframework.security.core.authority.SimpleGrantedAuthority;
//import org.springframework.security.core.userdetails.UserDetails;
//import org.springframework.security.core.userdetails.UserDetailsService;
//import org.springframework.security.core.userdetails.UsernameNotFoundException;
//import org.springframework.stereotype.Service;
//
//import java.time.LocalDateTime;
//import java.time.format.DateTimeFormatter;
//import java.util.ArrayList;
//
//@Service
//public class CustomUserDetailsService implements UserDetailsService {
//    private final UserService userService;
//
//    private final UserRepository userRepository;
//
//
//    public CustomUserDetailsService(UserService userService, UserRepository userRepository) {
//        this.userService = userService;
//        this.userRepository = userRepository;
//    }
//
//
//    @Override
//    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
//        var user = userService.getUserByUserName(username);
//        if (user != null) {
//            // Checking first the user if he is an ORG_ADMIN
//            if (user.getRole().getRoleCodeAsString().equals("ROLE_ORG_ADMIN")) {
//                //Checking if the Admin's Organisation is blocked or not
//                if (user.getOrganization().getBlockStatus()) {
//                    // Checking if the Organization blockExpirationTime is passed or not
//                    if (user.getOrganization().getBlockExpirationTime().isAfter(LocalDateTime.now())) {
//                        // Here if in case block is not expired, yet then I'll throw an exception with a msg showing to the user he is blocked
//                        LocalDateTime expirationTime = user.getOrganization().getBlockExpirationTime();
//
//                        throw new UserBlockedException(String.format("You are Blocked until %s", expirationTime.format(DateTimeFormatter.ofPattern("yyyy/MM/dd hh:mm a"))));
//                    } else {
//                        // Here if in case block is expired then I'll unblock the user and the organization then he can sign In again normally
//                        user.setBlockStatus(false);
//                        user.getOrganization().setBlockStatus(false);
//                        userRepository.save(user);
//                    }
//                }
//            }
//            var authorities = new ArrayList<SimpleGrantedAuthority>();
//            authorities.add(new SimpleGrantedAuthority(user.getRole().getRoleCodeAsString()));
//            return new CustomUser(user.getUsername(), user.getPassword(),
//                    authorities, user.getId(), user.getOrganization().getId());
//        }
//        throw new UsernameNotFoundException("User '" + username + "' doesn't exist");
//    }
//}
