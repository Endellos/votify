package com.example.votify.persistance;

import com.example.votify.domain.user.Organization;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface OrganizationRepository extends JpaRepository<Organization, Long> {

    @Query("SELECT DISTINCT o FROM Organization o " +
            "LEFT JOIN FETCH o.projects p " +
            "WHERE o.id = :organizationId")
    Optional<Organization> findWithProjectsById(@Param("organizationId") Long organizationId);


}
