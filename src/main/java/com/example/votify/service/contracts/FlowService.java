package com.example.votify.service.contracts;
import com.example.votify.domain.project.Flow;
import com.example.votify.domain.question.Question;
import java.util.List;

public interface FlowService {
    Flow createNewFlow();
    void pauseFlow();
    void resumeFlow();
    Flow getFlowById(Long id);
    List<Flow> getAllFlows();
    Flow addQuestionToTheFlow(Question question);
}
