package com.example.votify.persistance;

import com.example.votify.domain.user.OrganisationAdministrator;
import com.example.votify.domain.user.User;
import com.example.votify.domain.user.UserRole;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long>{
    Optional<User> findByUsername(String username);

    OrganisationAdministrator findByUsernameAndRole(String username, UserRole role);



}
