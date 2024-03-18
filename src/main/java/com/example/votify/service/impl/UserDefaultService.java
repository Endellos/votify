package com.example.votify.service.Impl;

import com.example.votify.domain.user.Facilitator;
import com.example.votify.domain.user.OrganisationAdministrator;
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
        return userRepository.findByUsername(username).orElse(null);
    }


    @Override
    public User getFacilitatorByUserName(String username) {
        return userRepository.findByUsernameAndRole(username, UserRole.FACILITATOR);
    }

}
