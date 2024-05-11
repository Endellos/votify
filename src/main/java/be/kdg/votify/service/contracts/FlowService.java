package be.kdg.votify.service.contracts;

import be.kdg.votify.presentation.dtos.flowDTOs.NewFlowDTO;
import be.kdg.votify.domain.project.Flow;
import be.kdg.votify.domain.project.Statement;
import be.kdg.votify.domain.project.Subtheme;
import be.kdg.votify.domain.question.Question;

import java.util.List;

public interface FlowService {
    Flow createNewFlow(NewFlowDTO flowDTO, int projectId);

    void pauseOrResumeFlow(Long id, boolean isActive);

    Flow getFlowById(Long id);

    List<Flow> getAllFlows();

    Flow saveFlow(Flow flow);

    Statement addNewStatement(Long id, String statement);

    Flow addStatementToTheFlow(Long flowId, Statement statement);

    Flow addQuestionToTheFlow(Long flowId, Question questionList);

    void deleteFlow(Long id);

    Flow addSubthemeToTheFlow(Long flowId, Subtheme subTheme);


    List<Flow> getAllFlowsForOrg(Long organizationId);
}
