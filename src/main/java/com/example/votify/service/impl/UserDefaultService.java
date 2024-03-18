package com.example.votify.service.impl;

<<<<<<< HEAD:src/main/java/com/example/votify/service/UserDefaultService.java
import com.example.votify.domain.user.Facilitator;
import com.example.votify.domain.user.OrganisationAdministrator;
=======
>>>>>>> origin/createProject:src/main/java/com/example/votify/service/impl/UserDefaultService.java
import com.example.votify.domain.user.User;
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

<<<<<<< HEAD:src/main/java/com/example/votify/service/UserDefaultService.java
    @Override
    public OrganisationAdministrator getOrganisationAdministratorByUserName(String username) {
        return userRepository.findByUsernameAndRole(username, UserRole.ORG_ADMIN);
    }

    @Override
    public Facilitator getFacilitatorByUserName(String username) {
        return null;
    }
=======

>>>>>>> origin/createProject:src/main/java/com/example/votify/service/impl/UserDefaultService.java
}
