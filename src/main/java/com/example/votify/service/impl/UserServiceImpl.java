package com.example.votify.service.impl;

import com.example.votify.domain.user.User;
import com.example.votify.domain.user.UserRole;
import com.example.votify.exceptions.EntityNotFoundException;
import com.example.votify.exceptions.UserNotFoundException;
import com.example.votify.persistance.UserRepository;
import com.example.votify.service.contracts.UserService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;

    private final BCryptPasswordEncoder bCryptPasswordEncoder;

    public UserServiceImpl(UserRepository userRepository, BCryptPasswordEncoder bCryptPasswordEncoder) {
        this.userRepository = userRepository;
        this.bCryptPasswordEncoder = bCryptPasswordEncoder;
    }

    @Override
    public User getUserByUserName(String username) {
        return userRepository.findByUsername(username).orElse(null);
    }


    @Override
    public User getFacilitatorByUserName(String username) {
        return userRepository.findByUsernameAndRole(username, UserRole.FACILITATOR);
    }



    @Override
    public User getUserByID(Long userId) {
        return userRepository.findById(userId).orElseThrow( () -> new UserNotFoundException("User not found"));
    }

    @Override

    public void updatePassword(Long userId, String password) {

        userRepository.updatePasswordById(bCryptPasswordEncoder.encode(password),userId);
    }

}
