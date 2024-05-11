package com.example.votify.service.impl;


import com.example.votify.domain.answer.Choice;
import com.example.votify.domain.idea.ContactInfo;
import com.example.votify.domain.idea.Proposal;
import com.example.votify.domain.project.Flow;
import com.example.votify.domain.project.Project;
import com.example.votify.domain.project.Statement;
import com.example.votify.domain.project.Subtheme;
import com.example.votify.domain.question.MultipleChoiceQuestion;
import com.example.votify.domain.user.Organization;
import com.example.votify.exceptions.ProjectNotFoundException;
import com.example.votify.persistance.ProjectRepository;
import com.example.votify.service.contracts.*;
import jakarta.transaction.Transactional;
import org.slf4j.Logger;
import org.springframework.stereotype.Service;

import java.awt.*;
import java.util.List;
import java.util.Optional;

@Service
public class ProjectServiceImpl implements ProjectService {
    private final ProjectRepository projectRepository;
    private final StatementService statementService;
    private final FlowService flowService;
    private final QuestionService questionService;

    private final MultipleChoiceQuestionService multipleChoiceQuestionService;

    private final OpenQuestionService openQuestionService;

    private final ScaleQuestionService scaleQuestionService;

    private final YesNoQuestionService yesNoQuestionService;

    private final ChoiceService choiceService;


    private final Logger logger = org.slf4j.LoggerFactory.getLogger(ProjectServiceImpl.class);


    public ProjectServiceImpl(ProjectRepository projectRepository, StatementService statementService, FlowService flowService, QuestionService questionService, MultipleChoiceQuestionService multipleChoiceQuestionService, OpenQuestionService openQuestionService, ScaleQuestionService scaleQuestionService, YesNoQuestionService yesNoQuestionService, ChoiceService choiceService) {
        this.projectRepository = projectRepository;
        this.statementService = statementService;
        this.flowService = flowService;
        this.questionService = questionService;
        this.multipleChoiceQuestionService = multipleChoiceQuestionService;
        this.openQuestionService = openQuestionService;
        this.scaleQuestionService = scaleQuestionService;
        this.yesNoQuestionService = yesNoQuestionService;
        this.choiceService = choiceService;
    }
    public Project createNewProject(Project project) {
       return projectRepository.save(project);
    }



//    @Transactional
//    @Override
//    public void deleteProjectById(Long id) {
//        final Project project = projectRepository.findById(id).orElseThrow(() -> new ProjectNotFoundException("Project not found"));
//        final List<Subtheme> subThemes = project.getSubthemes();
//        final List<Flow> flows = subThemes.stream().map(Subtheme::getFlows).flatMap(List::stream).toList();
//        final List<Statement> statementList = flows.stream().map(Flow::getStatement).toList();
//        final List<Proposal> proposals = subThemes.stream().map(Subtheme::getProposals).flatMap(List::stream).toList();
//        final ContactInfo contactInfo = proposals.stream().map(Proposal::getContactInfo).findFirst().orElse(null);
//        final List<Question> questions = flows.stream().map(Flow::getQuestionList).flatMap(List::stream).toList();
//        final List<Answer> answers = questions.stream().map(Question::getGenericAnswers).flatMap(List::stream).toList();
//
//        List<MultipleChoiceQuestion> multipleChoiceQuestions = multipleChoiceQuestionService.findAll();
//
//
//
//
//
////        delete all multiple choice questions
//
//
//        projectRepository.deleteById(id);
//
//
//    }


    @Transactional
    @Override
    public void deleteProjectById(Long id) {

        final Project project = projectRepository.findById(id)
                .orElseThrow(() -> new ProjectNotFoundException("Project not found"));
        final List<Subtheme> subThemes = project.getSubthemes();
        final List<Flow> flows = subThemes.stream().map(Subtheme::getFlows).flatMap(List::stream).toList();
        final List<Proposal> proposals = subThemes.stream().map(Subtheme::getProposals).flatMap(List::stream).toList();

       for (Flow f : flows) {
           Long flowId = f.getId();
           openQuestionService.deleteAllByFlowId(flowId);
           }
        for (Flow f : flows) {
            Long flowId = f.getId();
            List<MultipleChoiceQuestion> mcqs = multipleChoiceQuestionService.findAllByFlowId(flowId);
            List<Choice> choices = mcqs.stream().map(MultipleChoiceQuestion::getPossibleChoices).flatMap(List::stream).toList();
            for (Choice c : choices) {
                choiceService.deleteById(c.getId());
            }
            multipleChoiceQuestionService.deleteAllByFlowId(flowId);
        }
        for (Flow f : flows) {
            Long flowId = f.getId();
            scaleQuestionService.deleteAllByFlowId(flowId);
        }
        for (Flow f : flows) {
            Long flowId = f.getId();
            yesNoQuestionService.deleteAllByFlowId(flowId);
        }
        projectRepository.deleteById(id);
    }



    @Override
    public Project updateProject(Project project) {
        return projectRepository.save(project);
    }

    @Override
    public Project getProjectById(Long id) {
        Optional<Project> projectOptional = projectRepository.findById(id);
        return projectOptional.orElseThrow(() -> new ProjectNotFoundException("Project not found with id: " + id));
    }


    @Override
    public List<Project> getAllProjects(Organization organizationById) {
        return projectRepository.findAllByOrganizationId(organizationById.getId()).orElse(null);
    }

    @Override
    public Project getProjectByName(String title) {
        return projectRepository.findByName(title).orElse(null);
    }

    @Override
    public List<Subtheme> getSubthemesById(Long projectId) {
        return projectRepository.getSubthemesByProjectId(projectId).orElse(null);
    }
}