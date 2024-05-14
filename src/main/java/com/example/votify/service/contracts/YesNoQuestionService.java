package com.example.votify.service.contracts;
import com.example.votify.domain.question.YesNoQuestion;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface YesNoQuestionService {

    void deleteAllByFlowId(Long flowId);

    List<YesNoQuestion> findByFlowId(Long flowId);
}