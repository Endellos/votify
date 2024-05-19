package com.example.votify.service.contracts;

import com.example.votify.domain.question.OpenQuestion;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface OpenQuestionService {

    void deleteAllByFlowId(Long flowId);

    List<OpenQuestion> findAllByFlowId(Long id);

    void deleteById(Long id);
}
