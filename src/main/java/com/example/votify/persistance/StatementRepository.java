package com.example.votify.persistance;

import com.example.votify.domain.project.Statement;
import org.springframework.data.jpa.repository.JpaRepository;


public interface StatementRepository extends JpaRepository<Statement, Long> {

    Statement findByFlowId(Long flowId);


}
