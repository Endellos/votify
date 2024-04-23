package com.example.votify.service.contracts;
import com.example.votify.domain.user.User;

public interface UserService {
    User getUserByUserName(String username);
    User getFacilitatorByUserName(String username);
    User findById(Long id);
    void changePassword(Long id, String password);
}
