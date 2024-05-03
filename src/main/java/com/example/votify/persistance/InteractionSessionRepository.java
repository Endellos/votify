package com.example.votify.persistance;

import com.example.votify.domain.session.InteractionSession;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface InteractionSessionRepository extends JpaRepository<InteractionSession, Long> {
    InteractionSession findByInstallation_IdAndEndTimeNull(Long id);




}
