package com.example.votify.persistance;

import com.example.votify.domain.user.Organization;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface OrganizationRepository extends JpaRepository<Organization, Long>{
    @Query("SELECT o FROM Organization o LEFT JOIN FETCH o.organizationAdministrator oa WHERE o.id = :organizationId")
    Organization findOrganizationWithAdmin(Long organizationId);
}
