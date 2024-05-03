package com.example.votify.service.contracts;
import com.example.votify.domain.project.Flow;
import com.example.votify.domain.project.Notes;
import com.example.votify.domain.project.Statement;
import com.example.votify.domain.project.Subtheme;
import com.example.votify.domain.question.Question;
import com.example.votify.presentation.dtos.flowDTOs.NewFlowDTO;

import java.util.List;

public interface FlowService {
    Flow createNewFlow(NewFlowDTO flowDTO, int projectId);

    boolean pauseOrResumeFlow(Long id, boolean isActive);

    Flow getFlowById(Long id);

    List<Flow> getAllFlows();
    Flow saveFlow(Flow flow);

    Statement addNewStatement(Long id, String statement, String staticVisual, String dynamicVisual);

    Flow addStatementToTheFlow(Long flowId,Statement statement);

    Flow addQuestionToTheFlow(Long flowId, Question questionList);
    void deleteFlow(Long id);

    Flow addSubthemeToTheFlow(Long flowId, Subtheme subTheme);


    List<Flow> getAllFlowsForOrg(Long organizationId);
}
