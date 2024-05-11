package com.example.votify.service.contracts;
import org.springframework.stereotype.Service;

@Service
public interface YesNoQuestionService {

    void deleteAllByFlowId(Long flowId);

}