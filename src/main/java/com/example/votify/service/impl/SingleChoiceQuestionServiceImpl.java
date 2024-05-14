package com.example.votify.service.impl;

import com.example.votify.domain.question.SingleChoiceQuestion;
import com.example.votify.persistance.SingleChoiceQuestionRepository;
import com.example.votify.service.contracts.SingleChoiceQuestionService;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class SingleChoiceQuestionServiceImpl implements SingleChoiceQuestionService {

    private final SingleChoiceQuestionRepository singleChoiceQuestionRepository;

    public SingleChoiceQuestionServiceImpl(SingleChoiceQuestionRepository singleChoiceQuestionRepository) {
        this.singleChoiceQuestionRepository = singleChoiceQuestionRepository;
    }

    @Override
    public List<SingleChoiceQuestion> findByFlowId(Long flowId) {
        return singleChoiceQuestionRepository.findByFlowId(flowId);
    }
}
