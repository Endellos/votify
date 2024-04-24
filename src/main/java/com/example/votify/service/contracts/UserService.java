package com.example.votify.service.contracts;
import com.example.votify.domain.user.User;

public interface UserService {
    User getUserByUserName(String username);

    User getFacilitatorByUserName(String username);

    void setPassword(Long userId, String password);

    User getUserByID(Long userId);

    void updatePassword(User user, String password);
}
