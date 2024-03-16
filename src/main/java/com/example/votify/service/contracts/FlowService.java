package com.example.votify.service.contracts;

import com.example.votify.domain.project.Flow;
import com.example.votify.domain.project.Statement;
import com.example.votify.domain.question.Question;

import java.util.List;

public interface FlowService {
    Flow createNewFlow();

    boolean pauseOrResumeFlow(Long id, boolean isActive);

    Flow getFlowById(Long id);

    List<Flow> getAllFlows();

    Flow addQuestionToTheFlow(Question question);

    Statement addNewStatement(Long id, String statement, String staticVisual, String dynamicVisual);


}
