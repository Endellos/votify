package com.example.votify.persistance;
import com.example.votify.domain.user.User;
import com.example.votify.domain.user.UserRole;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long>{
    @Transactional
    @Modifying
    @Query("update User u set u.password = ?1 where u.id = ?2")
    void updatePasswordById(String password, Long id);
    Optional<User> findByUsername(String username);
    User findByUsernameAndRole(String username, UserRole userRole);

//    find by organization ID
//    Optional<User> findByOrganizationId(Long organizationId);

}
