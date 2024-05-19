package com.example.votify.service.contracts;
import com.example.votify.domain.question.SingleChoiceQuestion;
import org.springframework.stereotype.Service;

import java.util.List;

public interface SingleChoiceQuestionService {

     List<SingleChoiceQuestion> findByFlowId(Long flowId);

    List<SingleChoiceQuestion> findAllByFlowId(Long id);

    void deleteById(Long id);
}
