package com.example.votify.service.impl;

import com.example.votify.domain.answer.Answer;
import com.example.votify.domain.answer.Choice;
import com.example.votify.domain.project.Flow;
import com.example.votify.domain.question.*;

import com.example.votify.domain.question.Question;
import com.example.votify.exceptions.EntityNotFoundException;
import com.example.votify.exceptions.QuestionCreationException;
import com.example.votify.persistance.QuestionRepository;
import com.example.votify.presentation.dtos.questionDTOs.NewQuestionDTO;
import com.example.votify.presentation.dtos.questionDTOs.UpdateQuestionDTO;
import com.example.votify.service.contracts.ChoiceService;
import com.example.votify.service.contracts.FlowService;
import com.example.votify.service.contracts.QuestionService;
import jakarta.transaction.Transactional;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class QuestionServiceImpl implements QuestionService {
    private final QuestionRepository questionRepository;
   private final FlowService flowService;
    private final ModelMapper modelMapper;
    private final ChoiceService choiceService;

    @Autowired
    public QuestionServiceImpl(QuestionRepository questionRepository, FlowService flowService, ModelMapper modelMapper, ChoiceService choiceService) {
        this.questionRepository = questionRepository;
        this.flowService = flowService;
        this.modelMapper = modelMapper;
        this.choiceService = choiceService;
    }


    @Override
    @Transactional
    public Question addNewQuestion(NewQuestionDTO questionDTO, Long flowId) {
        Question question = switch (questionDTO.getQuestionType()) {
            case "SINGLE_CHOICE" -> modelMapper.map(questionDTO, SingleChoiceQuestion.class);
            case "MULTIPLE_CHOICE" -> modelMapper.map(questionDTO, MultipleChoiceQuestion.class);
            case "SCALE" -> modelMapper.map(questionDTO, ScaleQuestion.class);
            case "YES_NO" -> modelMapper.map(questionDTO, YesNoQuestion.class);
            case "OPEN" -> modelMapper.map(questionDTO, OpenQuestion.class);
            default -> throw new QuestionCreationException("Failed to create question: ");
        };
        try {
            Flow flow = flowService.getFlowById(flowId);
            question.setFlow(flow);

            if (question instanceof SingleChoiceQuestion){
                List<Choice> choices = mapChoices(questionDTO.getPossibleAnswerChoices());
                ((SingleChoiceQuestion) question).setPossibleChoices(choices);
                choiceService.saveAll(choices);
            }else if (question instanceof MultipleChoiceQuestion){
                List<Choice> choices = mapChoices(questionDTO.getPossibleAnswerChoices());
                ((MultipleChoiceQuestion) question).setPossibleChoices(choices);
                choiceService.saveAll(choices);
            }
            flow.addQuestion(question);
            return questionRepository.save(question);
        } catch (Exception e) {
            throw new QuestionCreationException("Failed to create question: " + e.getMessage());
        }

    }

    private List<Choice> mapChoices(List<String> choiceValues) {
        List<Choice> choices = new ArrayList<>();
        for(String value: choiceValues){
            Choice choice = new Choice();
            choice.setValue(value);
            choices.add(choice);
        }
        return choices;
    }

    @Override
    public Question getQuestionById(Long id) {
        return questionRepository.findById(id).orElseThrow(() -> new EntityNotFoundException("Question not found"));

    }


    @Override
    public List<Question> getAllQuestions() {
        return questionRepository.findAll();
    }


    @Override
    public void deleteQuestionById(Long id) {
        questionRepository.deleteById(id);
    }

    @Override
    public void updateQuestion(UpdateQuestionDTO questionDTO) {
        Question question;
        if (questionDTO.getQuestionType().equals("SingleChoice")) {
            question = modelMapper.map(questionDTO, SingleChoiceQuestion.class);
        } else if (questionDTO.getQuestionType().equals("MultipleChoice")) {
            question = modelMapper.map(questionDTO, MultipleChoiceQuestion.class);
        } else if (questionDTO.getQuestionType().equals("Scale")) {
            question = modelMapper.map(questionDTO, ScaleQuestion.class);
        } else if (questionDTO.getQuestionType().equals("Yes/No")) {
            question = modelMapper.map(questionDTO, ScaleQuestion.class);
        } else {
            question = modelMapper.map(questionDTO, OpenQuestion.class);
        }
        try {
            Flow flow = flowService.getFlowById(questionDTO.getFlowId());
            question.setFlow(flow);
            question.setId(question.getId());
            questionRepository.save(question);
        } catch (Exception ignored) {
        }
    }

    @Override
    public Question getQuestionWithAnswers(Long id) {
//        return questionRepository.findQuestionByIdWithAnswers(id);
        return null;
    }


    //edit question in case of a mistake in the content of the question
    @Override
    public Question editQuestion(Question question) {
        return questionRepository.save(question);
    }

    @Override
    public List<Question> getQuestionsPerFlowId(Long flowId) {
        return questionRepository.findByFlow_Id(flowId);
    }

    @Override
    @Transactional
    public List<Answer> getAnswersForQuestionId(Long questionId) {
        return questionRepository.findById(questionId).get().getGenericAnswers();
    }
}
