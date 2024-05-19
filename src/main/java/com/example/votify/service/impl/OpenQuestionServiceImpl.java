package com.example.votify.service.impl;

import com.example.votify.domain.question.OpenQuestion;
import com.example.votify.persistance.OpenQuestionRepository;
import com.example.votify.service.contracts.OpenQuestionService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OpenQuestionServiceImpl implements OpenQuestionService {

    private final OpenQuestionRepository openQuestionRepository;

    public OpenQuestionServiceImpl(OpenQuestionRepository openQuestionRepository) {
        this.openQuestionRepository = openQuestionRepository;
    }

    @Override
    public void deleteAllByFlowId(Long flowId) {
        openQuestionRepository.deleteAllByFlowId(flowId);
    }

    @Override
    public List<OpenQuestion> findAllByFlowId(Long id) {
        return openQuestionRepository.findAllByFlowId(id);
    }

    @Override
    public void deleteById(Long id) {
        openQuestionRepository.deleteById(id);
    }


}
