package com.example.votify.persistance;

import com.example.votify.domain.session.InteractionSession;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;


@Repository
public interface InteractionSessionRepository extends JpaRepository<InteractionSession, Long> {

    @EntityGraph(attributePaths = {"flows"})
    InteractionSession findByInstallation_IdAndEndTimeNull(Long id);

    List<InteractionSession> findByInstallation_Organization_IdAndEndTimeNull(Long id);
}
