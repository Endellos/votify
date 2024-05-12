package com.example.votify.service.impl;

import com.example.votify.domain.project.Statement;
import com.example.votify.exceptions.StatementNotFoundException;
import com.example.votify.persistance.StatementRepository;
import com.example.votify.service.contracts.StatementService;
import org.springframework.stereotype.Service;

@Service
public class StatementServiceImpl implements StatementService {

    private final StatementRepository statementRepository;

    public StatementServiceImpl(StatementRepository statementRepository) {
        this.statementRepository = statementRepository;
    }


    @Override
    public Statement getStatementById(Long flowId) {
        return statementRepository.findById(flowId).orElse(null);
    }

    @Override
    public Statement findStatementByFlowId(Long flowId) {
        return statementRepository.findByFlowId(flowId);
    }

    @Override
    public Statement updateStatement(Long statementId, String statement) {
        Statement statementToUpdate = statementRepository.findById(statementId).orElse(null);
        if (statementToUpdate == null) {
            throw new StatementNotFoundException("Statement not found");

        }else {
            statementToUpdate.setStatement(statement);
            return statementRepository.save(statementToUpdate);
        }
    }
}