package com.example.votify.service.contracts;

import com.example.votify.presentation.dtos.flowDTOs.NewFlowDTO;
import com.example.votify.domain.project.Flow;
import com.example.votify.domain.project.Statement;

import java.util.List;

public interface FlowService {
    Flow createNewFlow(NewFlowDTO flowDTO, Long projectId);

    void pauseOrResumeFlow(Long id, boolean isActive);

    Flow getFlowById(Long id);

    List<Flow> getAllFlows();

    Flow saveFlow(Flow flow);

    Statement addNewStatement(Long id, String statement);

    void deleteFlow(Long id);

    List<Flow> getAllFlowsForOrg(Long organizationId);
}
