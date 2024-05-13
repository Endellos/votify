package com.example.votify.service.impl;

import com.example.votify.domain.project.*;
import com.example.votify.domain.question.Question;
import com.example.votify.exceptions.EntityNotFoundException;

import com.example.votify.exceptions.FlowNotFoundException;
import com.example.votify.exceptions.SubthemeNotFoundException;
import com.example.votify.persistance.FlowRepository;
import com.example.votify.persistance.QuestionRepository;
import com.example.votify.persistance.StatementRepository;
import com.example.votify.presentation.dtos.flowDTOs.NewFlowDTO;
import com.example.votify.service.contracts.FlowService;
import com.example.votify.service.contracts.MultipleChoiceQuestionService;
import com.example.votify.service.contracts.OpenQuestionService;
import com.example.votify.service.contracts.SubthemeService;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FlowServiceImpl implements FlowService {

    private final FlowRepository flowRepository;
    private final StatementRepository statementRepository;
    private final QuestionRepository questionRepository;
    private final SubthemeService subthemeService;
    private final MultipleChoiceQuestionService multipleChoiceQuestionService;

    private final OpenQuestionService openQuestionService;

    @Autowired
    public FlowServiceImpl(FlowRepository repository,
                           StatementRepository statementRepository,
                           QuestionRepository questionRepository,
                           SubthemeService subthemeService, MultipleChoiceQuestionService multipleChoiceQuestionService, OpenQuestionService openQuestionService) {
        this.flowRepository = repository;
        this.statementRepository = statementRepository;
        this.questionRepository = questionRepository;
        this.subthemeService = subthemeService;
        this.multipleChoiceQuestionService = multipleChoiceQuestionService;
        this.openQuestionService = openQuestionService;
    }

    @Override
    @Transactional
    public Flow createNewFlow(NewFlowDTO newFlowDTO, int projectId) {
        final Flow flow = new Flow();
        Subtheme subtheme = subthemeService.getByNameAndProjectId(newFlowDTO.subtheme(), projectId);
        if (subtheme == null) {
            throw new SubthemeNotFoundException("Subtheme not found");
        }
        flow.setSubtheme(subtheme);
        flow.setName(newFlowDTO.name());
        flow.setFlowType(FlowType.valueOf(newFlowDTO.flowType()));
        flow.setSubtheme(subtheme);
        return flowRepository.save(flow);
    }


    @Override
    public void pauseOrResumeFlow(Long id, boolean isActive) {
        Flow flow = flowRepository.getFlowById(id).orElseThrow(() -> new FlowNotFoundException("Flow not found"));
        flow.setActive(isActive);
        flowRepository.save(flow);
    }


    @Override
    public Flow getFlowById(Long id) {

        return flowRepository.getFlowById(id).orElseThrow(() -> new EntityNotFoundException("Flow not found"));
    }


    @Override
    public List<Flow> getAllFlows() {
        return flowRepository.findAll();
    }

    @Override
    public Flow saveFlow(Flow flow) {
        return flowRepository.save(flow);
    }

    @Transactional
    @Override
    public Statement addNewStatement(Long id, String content) {
        Flow flow = flowRepository.getFlowById(id).orElse(null);
        if (flow == null) {
            throw new FlowNotFoundException("Flow not found");
        }
        Statement statement = new Statement(content);
        statement.setFlow(flow);
        flow.setStatement(statement);

        flowRepository.save(flow);
        return statementRepository.save(statement);

    }


//    TODO: FIX THIS
//    @Override
//    public Flow addNoteToTheFlow(Flow flow, Notes notes) {
//        List<Notes> notesList = flow.getNotes();
//        notesList.add(notes);
//        flow.setNotes(notesList);
//        flowRepository.save(flow);
//        return flow;
//    }


    @Override
    public Flow addStatementToTheFlow(Long flowId, Statement statement) {
        Flow flow = flowRepository.getFlowById(flowId).orElse(null);
        flow.setStatement(statement);
        flowRepository.save(flow);
        return flow;
    }


    @Override
    public Flow addQuestionToTheFlow(Long flowId, Question questionList) {
        Flow flow = flowRepository.getFlowById(flowId).orElse(null);
        List<Question> questions = flow.getQuestionList();
        questions.add(questionList);
        flow.setQuestionList(questions);
        flowRepository.save(flow);
        return flow;
    }


    @Override
    @Transactional
    public void deleteFlow(Long id) {
        multipleChoiceQuestionService.deleteAllByFlowId(id);
        openQuestionService.deleteAllByFlowId(id);

        flowRepository.deleteById(id);
    }

    @Override
    public Flow addSubthemeToTheFlow(Long flowId, Subtheme subTheme) {
        Flow flow = flowRepository.getFlowById(flowId).orElse(null);
        flow.setSubtheme(subTheme);
        flowRepository.save(flow);
        return flow;

    }

    @Override
    public List<Flow> getAllFlowsForOrg(Long organizationId) {
        return flowRepository.findAllByOrganizationId(organizationId).orElseThrow(() -> new FlowNotFoundException("Flows were not found"));
    }


}
