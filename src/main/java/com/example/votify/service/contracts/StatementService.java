package com.example.votify.service.contracts;

import com.example.votify.domain.project.Statement;
import org.springframework.stereotype.Service;

@Service
public interface StatementService {
    Statement findStatementByFlowId(Long flowId);

    Statement updateStatement(Long statementId, String statement);
}