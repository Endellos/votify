package com.example.votify.persistance;

import com.example.votify.domain.project.Project;
import com.example.votify.domain.project.Subtheme;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ProjectRepository extends JpaRepository<Project, Long> {
    Optional<Project> findByName(String name);

    @Query("SELECT s FROM Subtheme s WHERE s.project.id = :projectId")
    Optional<List<Subtheme>> getSubthemesByProjectId(Long projectId);

    //    @Query("SELECT p FROM Project p WHERE p.organization.id = :organizationId")
//    Optional<List<Project>> getProjectsByOrganizationId(Long id);
    Optional<List<Project>> findAllByOrganizationId(Long organizationId);
}
