package com.example.votify.service.contracts;
import com.example.votify.domain.question.SingleChoiceQuestion;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface SingleChoiceQuestionService {

     List<SingleChoiceQuestion> findByFlowId(Long flowId);

}
