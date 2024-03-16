package com.example.votify.service.Impl;

import com.example.votify.domain.project.Flow;
import com.example.votify.domain.project.Statement;
import com.example.votify.domain.question.Question;
import com.example.votify.persistance.FlowRepository;
import com.example.votify.persistance.StatementRepository;
import com.example.votify.service.contracts.FlowService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FlowServiceImpl implements FlowService {


    private final FlowRepository flowRepository;

    private final StatementRepository statementRepository;


    public FlowServiceImpl(FlowRepository repository, StatementRepository statementRepository) {
        this.flowRepository = repository;
        this.statementRepository = statementRepository;
    }

    @Override
    public Flow createNewFlow() {
        return null;
    }

    @Override
    public boolean pauseOrResumeFlow(Long id, boolean isActive) {
        Flow fLow = flowRepository.getFlowById(id).orElse(null);
        if (fLow == null) {
            return false;
        }
        fLow.setActive(isActive);
        flowRepository.save(fLow);
        return true;
    }


    @Override
    public Flow getFlowById(Long id) {
        return flowRepository.getFlowById(id).orElse(null);
    }

    @Override
    public List<Flow> getAllFlows() {
        return null;
    }

    @Override
    public Flow addQuestionToTheFlow(Question question) {
        return null;
    }

    @Override
    public Statement addNewStatement(Long id, String statement, String staticVisual, String dynamicVisual) {
        Flow flow = flowRepository.getFlowById(id).orElse(null);
        if (flow == null) {
            return null;
        }

        Statement s = new Statement();
        s.setStatement(statement);
        s.setDynamicVisual(dynamicVisual);
        s.setStaticVisual(staticVisual);

        flow.setStatement(s);

        flowRepository.save(flow);
        return statementRepository.save(s);

    }


}
