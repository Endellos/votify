package com.example.votify.persistance;

import com.example.votify.domain.project.Subtheme;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface SubthemeRepository extends JpaRepository<Subtheme, Long> {

    @Query("SELECT s FROM Subtheme s WHERE s.project.id = :projectId AND s.name = :subthemeName")
    Subtheme findByProjectIdAndName(Long projectId, String subthemeName);

    @Query("SELECT s FROM Subtheme s LEFT JOIN FETCH s.flows WHERE s.project.id = :projectId")
    List<Subtheme> findByProjectIdWithFlows(Long projectId);

    @Query("SELECT s FROM Subtheme s JOIN s.flows f WHERE f.id = :flowId")
    Optional<Subtheme> findByFlowId(Long flowId);
}