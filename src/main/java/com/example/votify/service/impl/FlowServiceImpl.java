package com.example.votify.service.impl;

import com.example.votify.domain.project.*;
import com.example.votify.domain.question.*;
import com.example.votify.exceptions.EntityNotFoundException;
import com.example.votify.domain.answer.Choice;
import com.example.votify.exceptions.FlowNotFoundException;
import com.example.votify.persistance.FlowRepository;
import com.example.votify.persistance.ProjectRepository;
import com.example.votify.persistance.QuestionRepository;
import com.example.votify.persistance.StatementRepository;
import com.example.votify.presentation.dtos.flowDTOs.NewFlowDTO;
import com.example.votify.service.contracts.*;
import jakarta.transaction.Transactional;
import org.slf4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FlowServiceImpl implements FlowService {

    private final FlowRepository flowRepository;
    private final StatementRepository statementRepository;
    private final QuestionRepository questionRepository;
    private final SubthemeService subthemeService;
    private final ProjectRepository projectRepository;
    private final OpenQuestionService openQuestionService;
    private final ScaleQuestionService scaleQuestionService;
    private final MultipleChoiceQuestionService multipleChoiceQuestionService;
    private final YesNoQuestionService yesNoQuestionService;
    private final SingleChoiceQuestionService singleChoiceQuestionService;
    private final ChoiceService choiceService;

    Logger logger = org.slf4j.LoggerFactory.getLogger(this.getClass());

    @Autowired
    public FlowServiceImpl(FlowRepository repository, StatementRepository statementRepository, QuestionRepository questionRepository, SubthemeService subthemeService, ProjectRepository projectRepository, OpenQuestionService openQuestionService, ScaleQuestionService scaleQuestionService, MultipleChoiceQuestionService multipleChoiceQuestionService, YesNoQuestionService yesNoQuestionService, SingleChoiceQuestionService singleChoiceQuestionService, ChoiceService choiceService) {
        this.flowRepository = repository;
        this.statementRepository = statementRepository;
        this.questionRepository = questionRepository;
        this.subthemeService = subthemeService;
        this.projectRepository = projectRepository;
        this.openQuestionService = openQuestionService;
        this.scaleQuestionService = scaleQuestionService;
        this.multipleChoiceQuestionService = multipleChoiceQuestionService;
        this.yesNoQuestionService = yesNoQuestionService;
        this.singleChoiceQuestionService = singleChoiceQuestionService;
        this.choiceService = choiceService;
    }

    @Override
    @Transactional
    public Flow createNewFlow(NewFlowDTO newFlowDTO, Long projectId) {
        final Flow flow = new Flow();

        projectRepository.findById(projectId).orElseThrow(() -> new EntityNotFoundException("Project Not Found"));

        Subtheme subtheme = subthemeService.getByNameAndProjectId(newFlowDTO.subtheme(), projectId);
        if (subtheme == null) {
            throw new EntityNotFoundException("Subtheme not found");
        }
        flow.setSubtheme(subtheme);
        flow.setName(newFlowDTO.name());
        flow.setFlowType(FlowType.valueOf(newFlowDTO.flowType()));
        return flowRepository.save(flow);
    }


    @Override
    public void pauseOrResumeFlow(Long id, boolean isActive) {
        Flow flow = flowRepository.getFlowById(id).orElseThrow(() -> new EntityNotFoundException("Flow not found"));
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
    public void deleteFlow(Long id) {

        List<MultipleChoiceQuestion> multipleChoiceQuestions = multipleChoiceQuestionService.findAllByFlowId(id);
        if (multipleChoiceQuestions != null) {
           for (MultipleChoiceQuestion mcq : multipleChoiceQuestions) {
               List<Choice> choices = mcq.getPossibleChoices();
               for (Choice c : choices) {
                   choiceService.deleteById(c.getId());
               }
               multipleChoiceQuestionService.deleteById(mcq.getId());
               logger.info("Deleted multiple choice question with id: " + mcq.getId());
           }

        }

        List<OpenQuestion> openQuestions = openQuestionService.findAllByFlowId(id);
        if (openQuestions != null) {
            openQuestions.forEach(openQuestion -> {
                openQuestionService.deleteById(openQuestion.getId());
                logger.info("Deleted open question with id: " + openQuestion.getId());
            });
        }

        List<ScaleQuestion> scaleQuestions = scaleQuestionService.findAllByFlowId(id);
        if (scaleQuestions != null){
            scaleQuestions.forEach(scaleQuestion -> {
                scaleQuestionService.deleteById(scaleQuestion.getId());
                logger.info("Deleted scale question with id: " + scaleQuestion.getId());
            });
        }


        List<YesNoQuestion> yesNoQuestions = yesNoQuestionService.findAllByFlowId(id);
        if(yesNoQuestions != null){
            yesNoQuestions.forEach(yesNoQuestion -> {
                yesNoQuestionService.deleteById(yesNoQuestion.getId());
                logger.info("Deleted yes/no question with id: " + yesNoQuestion.getId());
            });
        }



        List<SingleChoiceQuestion> singleChoiceQuestions = singleChoiceQuestionService.findAllByFlowId(id);
        if (singleChoiceQuestions != null){
            singleChoiceQuestions.forEach(singleChoiceQuestion -> {
                singleChoiceQuestionService.deleteById(singleChoiceQuestion.getId());
                logger.info("Deleted single choice question with id: " + singleChoiceQuestion.getId());
            });
        }


        Statement statement = statementRepository.findByFlowId(id);
        if (statement != null) {
            statementRepository.deleteById(statement.getId());
        }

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
