//package com.example.votify.security;
//import com.example.votify.service.contracts.UserService;
//import org.springframework.security.core.authority.SimpleGrantedAuthority;
//import org.springframework.security.core.userdetails.UserDetails;
//import org.springframework.security.core.userdetails.UserDetailsService;
//import org.springframework.security.core.userdetails.UsernameNotFoundException;
//import org.springframework.stereotype.Service;
//import java.util.ArrayList;
//
//@Service
//public class CustomUserDetailsServiceImpl implements UserDetailsService {
//    private final UserService userService;
//
//    public CustomUserDetailsServiceImpl(UserService userService) {
//        this.userService = userService;
//    }
//
//    @Override
//    public UserDetails loadUserByUsername(String username)
//            throws UsernameNotFoundException {
//
//        final var applicationUser = userService.getUserByUserName(username);
//
//        if (applicationUser != null) {
//
//            var authorities = new ArrayList<SimpleGrantedAuthority>();
//
//            authorities.add(
//                    new SimpleGrantedAuthority(applicationUser.getRole().getRoleCodeAsString())
//            );
//
//            return new CustomUser(
//                    applicationUser.getUsername(),
//                    applicationUser.getPassword(),
//                    authorities,
//                    applicationUser.getId(),
//                    applicationUser.getOrganization().getId()
//            );
//        }
//        throw new UsernameNotFoundException("User '" + username + "' doesn't exist");
//    }
//}
