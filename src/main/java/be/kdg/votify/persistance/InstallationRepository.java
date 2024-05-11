package be.kdg.votify.persistance;

import be.kdg.votify.domain.session.Installation;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface InstallationRepository extends JpaRepository<Installation, Long> {
    List<Installation> findByOrganization_Id(Long id);


//    @Query("SELECT  i FROM Installation i  JOIN FETCH i.flows f WHERE i.id = :installationId")
//    Installation findByIdWithFlows(@Param("installationId") Long installationId);
}
