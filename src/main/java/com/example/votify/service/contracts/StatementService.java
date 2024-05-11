package com.example.votify.service.contracts;
import com.example.votify.domain.project.Statement;
import org.springframework.stereotype.Service;

@Service
public interface StatementService {
    void addStatement(Statement statement);
    void deleteStatement(Long flowId);
    void getStatement(Long flowId);
}