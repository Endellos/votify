package com.example.votify.service.impl;
import com.example.votify.persistance.YesNoQuestionRepository;
import com.example.votify.service.contracts.YesNoQuestionService;
import org.springframework.stereotype.Service;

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
}
