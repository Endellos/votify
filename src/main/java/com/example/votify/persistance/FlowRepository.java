package com.example.votify.persistance;
import com.example.votify.domain.project.Flow;
import com.example.votify.domain.project.FlowType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import java.util.Optional;

public interface FlowRepository extends JpaRepository<Flow, Long> {
    Optional<Flow> getFlowById(Long id);

    @Query("SELECT f FROM Flow f WHERE f.flowType = ?1")
    Optional<Flow> getFlowByFlowType(FlowType flowType);



}
