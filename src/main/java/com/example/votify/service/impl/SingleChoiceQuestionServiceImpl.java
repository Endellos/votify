package com.example.votify.service.impl;

import com.example.votify.domain.question.SingleChoiceQuestion;
import com.example.votify.persistance.SingleChoiceQuestionRepository;
import com.example.votify.service.contracts.SingleChoiceQuestionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SingleChoiceQuestionServiceImpl implements SingleChoiceQuestionService {


    private final SingleChoiceQuestionRepository singleChoiceQuestionRepository;

    @Autowired
    public SingleChoiceQuestionServiceImpl(SingleChoiceQuestionRepository singleChoiceQuestionRepository) {
        this.singleChoiceQuestionRepository = singleChoiceQuestionRepository;
    }


    @Override
    public List<SingleChoiceQuestion> findByFlowId(Long flowId) {
        return singleChoiceQuestionRepository.findByFlowId(flowId);
    }

    @Override
    public List<SingleChoiceQuestion> findAllByFlowId(Long id) {
        return singleChoiceQuestionRepository.findAllByFlow_Id(id);
    }

    @Override
    public void deleteById(Long id) {
        singleChoiceQuestionRepository.deleteById(id);
    }
}
