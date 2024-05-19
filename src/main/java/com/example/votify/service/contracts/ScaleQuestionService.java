package com.example.votify.service.contracts;

import com.example.votify.domain.question.ScaleQuestion;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface ScaleQuestionService {

        void deleteAllByFlowId(Long flowId);

    List<ScaleQuestion> findAllByFlowId(Long id);

    void deleteById(Long id);
}
