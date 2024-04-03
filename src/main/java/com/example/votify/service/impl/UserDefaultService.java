package com.example.votify.service.impl;

import com.example.votify.domain.user.User;
import com.example.votify.domain.user.UserRole;
import com.example.votify.persistance.UserRepository;
import com.example.votify.service.contracts.UserService;
import org.springframework.stereotype.Service;

@Service
public class UserDefaultService implements UserService {

    private UserRepository userRepository;

    public UserDefaultService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public User getUserByUserName(String username) {
        return userRepository.findByUsername(username).orElseThrow();
    }


    @Override
    public User getFacilitatorByUserName(String username) {
        return userRepository.findByUsernameAndRole(username, UserRole.FACILITATOR);
    }

}
