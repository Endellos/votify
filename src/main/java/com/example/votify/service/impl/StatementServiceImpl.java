package com.example.votify.service.impl;

import com.example.votify.domain.project.Statement;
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
    public void addStatement(Statement statement) {
        statementRepository.save(statement);
    }

    @Override
    public void deleteStatement(Long flowId) {
        statementRepository.deleteByFlowId(flowId);
    }

    @Override
    public void getStatement(Long flowId) {
        statementRepository.findByFlowId(flowId);
    }
}