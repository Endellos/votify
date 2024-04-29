package com.example.votify.persistance;
import com.example.votify.domain.user.Facilitator;
import com.example.votify.domain.user.User;
import com.example.votify.domain.user.UserRole;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long>{
    @Transactional
    @Modifying
    @Query("update User u set u.password = ?1 where u.id = ?2")
    void updatePasswordById(String password, Long id);
    Optional<User> findByUsername(String username);
    Optional<User> findByUsernameAndRole(String username, UserRole userRole);

    @Query("SELECT u FROM User u WHERE u.organization.id = :organizationId AND u.role = 'FACILITATOR'")
    List<User> getFacilitatorsByOrganization(@Param("organizationId") Long organizationId);



//    find by organization ID
//    Optional<User> findByOrganizationId(Long organizationId);

}
