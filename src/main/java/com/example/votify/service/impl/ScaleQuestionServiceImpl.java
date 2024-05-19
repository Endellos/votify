package com.example.votify.service.impl;
import com.example.votify.domain.question.ScaleQuestion;
import com.example.votify.persistance.ScaleQuestionRepository;
import com.example.votify.service.contracts.ScaleQuestionService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ScaleQuestionServiceImpl implements ScaleQuestionService {

    private final ScaleQuestionRepository scaleQuestionRepository;

    public ScaleQuestionServiceImpl(ScaleQuestionRepository scaleQuestionRepository) {
        this.scaleQuestionRepository = scaleQuestionRepository;
    }

    @Override
    public void deleteAllByFlowId(Long flowId) {
        scaleQuestionRepository.deleteAllByFlowId(flowId);
    }

    @Override
    public List<ScaleQuestion> findAllByFlowId(Long id) {
        return scaleQuestionRepository.findAllByFlowId(id);
    }

    @Override
    public void deleteById(Long id) {
        scaleQuestionRepository.deleteById(id);
    }
}
