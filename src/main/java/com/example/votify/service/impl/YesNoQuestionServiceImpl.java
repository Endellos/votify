package com.example.votify.service.impl;
import com.example.votify.domain.question.YesNoQuestion;
import com.example.votify.persistance.YesNoQuestionRepository;
import com.example.votify.service.contracts.YesNoQuestionService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class YesNoQuestionServiceImpl implements YesNoQuestionService {
    private final YesNoQuestionRepository yesNoQuestionRepository;
    public YesNoQuestionServiceImpl(YesNoQuestionRepository yesNoQuestionRepository) {
        this.yesNoQuestionRepository = yesNoQuestionRepository;
    }
    @Override
    public void deleteAllByFlowId(Long flowId) {
        yesNoQuestionRepository.deleteAllByFlow_Id(flowId);
    }

    @Override
    public List<YesNoQuestion> findAllByFlowId(Long id) {
        return yesNoQuestionRepository.findAllByFlow_Id(id);
    }

    @Override
    public void deleteById(Long id) {
        yesNoQuestionRepository.deleteById(id);
    }
}
