package com.example.votify.service.Impl;
import com.example.votify.domain.project.Flow;
import com.example.votify.domain.question.Question;
import com.example.votify.presentation.dtos.flowDTOs.FlowDTO;
import com.example.votify.service.contracts.FlowService;
import java.util.List;

public class FlowServiceImpl implements FlowService {


    @Override
    public Flow createNewFlow(FlowDTO flowDTO) {
        Flow flow = new Flow();
        // other attributes are null at this moment and we add them later in the add question to the flow page
        flow.setFlowType(flowDTO.getFlowType());
        return flow;
    }


    @Override
    public void pauseFlow() {
    }

    @Override
    public void resumeFlow() {
    }

    @Override
    public Flow getFlowById(Long id) {
        return null;
    }

    @Override
    public List<Flow> getAllFlows() {
        return null;
    }

    @Override
    public Flow addQuestionToTheFlow(Question question) {
        return null;
    }
}
