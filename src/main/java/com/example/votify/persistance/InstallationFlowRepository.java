package com.example.votify.persistance;

import com.example.votify.domain.session.InstallationFlow;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface InstallationFlowRepository extends JpaRepository<InstallationFlow, Long> {
    void deleteByInstallationIdAndFlowId(Long installationId, Long flowId);

    Optional<InstallationFlow> findByInstallationIdAndFlowId(Long installationId, Long flowId);
}
