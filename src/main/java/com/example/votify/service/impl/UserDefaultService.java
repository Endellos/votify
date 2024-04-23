package com.example.votify.service.impl;
import com.example.votify.domain.user.User;
import com.example.votify.persistance.UserRepository;
import com.example.votify.service.contracts.UserService;
import org.springframework.stereotype.Service;
import java.util.Objects;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import static com.example.votify.domain.user.UserRole.*;

@Service
public class UserDefaultService implements UserService {

    private final UserRepository userRepository;

    public UserDefaultService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public User getUserByUserName(String username) {
        return userRepository.findByUsername(username).orElse(null);
    }


    @Override
    public User getFacilitatorByUserName(String username) {
        return userRepository.findByUsernameAndRole(username, FACILITATOR);
    }

    @Override
    public User findById(Long id) {
        return userRepository.findById(id).orElse(null);
    }

    @Override
    public void changePassword(Long id, String newPassword) {
        User organizationAdministrator = userRepository.findById(id).orElse(null);
        if (newPassword == null || newPassword.isEmpty()) {
            throw new IllegalArgumentException("Password cannot be empty");
        }

        if (newPassword.length() < 8 ||
                newPassword.equals(Objects.requireNonNull(organizationAdministrator).getPassword()) ||
                newPassword.equals(organizationAdministrator.getFirstName()) ||
                newPassword.equals(organizationAdministrator.getLastName()) ||
                !isPasswordValid(newPassword) ||
                newPassword.equals(organizationAdministrator.getUsername())) {
            throw new IllegalArgumentException("Invalid new password");
        } else {

            organizationAdministrator.setPassword(newPassword);
            userRepository.save(organizationAdministrator);
        }

    }

    private boolean isPasswordValid(String password) {
        String regex = "^(?=.*[0-9])(?=.*[a-zA-Z])(?=.*[@#$%^&+=!])(?=\\S+$).{8,}$";
        Pattern pattern = Pattern.compile(regex);
        Matcher matcher = pattern.matcher(password);
        return matcher.matches();
    }

}
