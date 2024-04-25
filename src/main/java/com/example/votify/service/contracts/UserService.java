package com.example.votify.service.contracts;
import com.example.votify.domain.user.User;

public interface UserService {
    User getUserByUserName(String username);

    User getFacilitatorByUserName(String username);



    User getUserByID(Long userId);

    void updatePassword(Long userId, String password);
}
