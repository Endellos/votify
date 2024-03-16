package com.example.votify.persistance;

import com.example.votify.domain.project.Flow;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface FlowRepository extends JpaRepository<Flow, Long> {


    Optional<Flow> getFlowById(Long id);
}
