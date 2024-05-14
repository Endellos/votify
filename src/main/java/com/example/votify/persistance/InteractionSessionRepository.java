package com.example.votify.persistance;

import com.example.votify.domain.project.Flow;
import com.example.votify.domain.session.InteractionSession;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Repository
public interface InteractionSessionRepository extends JpaRepository<InteractionSession, Long> {

    @EntityGraph(attributePaths = {"flows"})
    InteractionSession findByInstallation_IdAndEndTimeNull(Long id);

    List<InteractionSession> findByInstallation_Organization_IdAndEndTimeNull(Long id);

    @Transactional
    @Modifying
    @Query("update InteractionSession i set i.flows = ?1 where i.id = ?2")
    int updateFlowsById(Flow flows, Long id);

}
