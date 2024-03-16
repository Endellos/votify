package com.example.votify.service;

import com.example.votify.domain.user.Facilitator;
import com.example.votify.domain.user.OrganisationAdministrator;
import com.example.votify.domain.user.User;
import com.example.votify.domain.user.UserRole;
import com.example.votify.persistance.UserRepository;
import org.springframework.stereotype.Service;

@Service
public class UserDefaultService implements UserService{

    private UserRepository userRepository;

    public UserDefaultService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public User getUserByUserName(String username) {
        return userRepository.findByUsername(username).orElse(null);
    }

    @Override
    public OrganisationAdministrator getOrganisationAdministratorByUserName(String username) {
        return userRepository.findByUsernameAndRole(username, UserRole.ORG_ADMIN);
    }

    @Override
    public Facilitator getFacilitatorByUserName(String username) {
        return null;
    }
}
