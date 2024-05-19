package com.example.votify.service.contracts;

import com.example.votify.domain.question.MultipleChoiceQuestion;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface MultipleChoiceQuestionService {


    void deleteAllByFlowId(Long flowId);

    List<MultipleChoiceQuestion> findAllByFlowId(Long flowId);

    void deleteById(Long id);
}
