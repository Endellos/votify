package com.example.votify.persistance;

import com.example.votify.domain.session.Installation;
import com.example.votify.domain.user.Organization;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

public interface InstallationRepository extends JpaRepository<Installation, Long> {
    List<Installation> findByOrganization_Id(Long id);

    @Transactional
    @Modifying
    @Query("delete from Installation i where i.organization = ?1")
    void deleteByOrganization(Organization organization);





}
