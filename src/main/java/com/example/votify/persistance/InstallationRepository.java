package com.example.votify.persistance;

import com.example.votify.domain.session.Installation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;


@Repository
public interface InstallationRepository extends JpaRepository<Installation, Long> {
    List<Installation> findByOrganization_Id(Long id);


//    @Query("SELECT  i FROM Installation i  JOIN FETCH i.flows f WHERE i.id = :installationId")
//    Installation findByIdWithFlows(@Param("installationId") Long installationId);
}
