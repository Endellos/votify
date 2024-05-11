package com.example.votify.persistance;

import com.example.votify.domain.project.Statement;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface StatementRepository extends JpaRepository<Statement, Long> {

    @Query("select s from Statement s where s.flow.id = ?1")
    Statement findByFlowId(Long flowId);

    @Query("delete from Statement s where s.flow.id = ?1")
    void deleteByFlowId(Long flowId);

}
