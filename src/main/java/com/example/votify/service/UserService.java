package com.example.votify.service;

import com.example.votify.domain.user.OrganisationAdministrator;
import com.example.votify.domain.user.User;

public interface UserService {
    User getUserByUserName(String username);

OrganisationAdministrator getOrganisationAdministratorByUserName(String username);
}
