package com.example.votify.service.impl;
import com.example.votify.domain.question.MultipleChoiceQuestion;
import com.example.votify.persistance.MultipleChoiceQuestionRepository;
import com.example.votify.service.contracts.MultipleChoiceQuestionService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MultipleChoiceQuestionServiceImpl implements MultipleChoiceQuestionService {

    private final MultipleChoiceQuestionRepository multipleChoiceQuestionRepository;

    public MultipleChoiceQuestionServiceImpl(MultipleChoiceQuestionRepository multipleChoiceQuestionRepository) {
        this.multipleChoiceQuestionRepository = multipleChoiceQuestionRepository;
    }


    @Override
    public void deleteAllByFlowId(Long flowId) {
        multipleChoiceQuestionRepository.deleteAllByFlowId(flowId);
    }

    @Override
    public List<MultipleChoiceQuestion> findAllByFlowId(Long flowId) {
        return multipleChoiceQuestionRepository.findAllByFlowId(flowId);
    }


}
