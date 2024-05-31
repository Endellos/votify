package com.example.votify.service.impl;

import com.example.votify.domain.answer.*;
import com.example.votify.domain.question.*;
import com.example.votify.exceptions.EntityNotFoundException;
import com.example.votify.persistance.AnswerRepository;
import com.example.votify.presentation.dtos.answerDTOs.*;
import com.example.votify.service.contracts.AnswerService;
import com.example.votify.service.contracts.ChoiceService;
import com.example.votify.service.contracts.QuestionService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class AnswerServiceImpl implements AnswerService {

    private final AnswerRepository answerRepository;
    private final QuestionService questionService;

    private final ChoiceService choiceService;

    private Logger logger = LoggerFactory.getLogger(AnswerServiceImpl.class);

    public AnswerServiceImpl(AnswerRepository answerRepository, QuestionService questionService, ChoiceService choiceService) {
        this.answerRepository = answerRepository;
        this.questionService = questionService;
        this.choiceService = choiceService;
    }

    @Override
    public Answer createAnswer(Answer answer) {
        return answerRepository.save(answer);
    }

    @Override
    public Answer getAnswerById(Long id) {
        return null;
    }

    @Override
    public Answer getAnswerByQuestionId(Long questionId) {
        return null;
    }


    @Override
    public List<Answer> getAllAnswer() {
        return answerRepository.findAll();
    }

    @Override
    public Answer save(Answer answer) {
        return answerRepository.save(answer);
    }

    @Override
    @Transactional
    public void createMultipleChoiceAnswer(NewMultipleChoiceAnswerDTO newDto) {
        // Fetch the necessary data for creating a MultipleChoiceAnswer
        MultipleChoiceAnswer multipleChoiceAnswer = new MultipleChoiceAnswer();
        multipleChoiceAnswer.setAnswerDateTime(LocalDateTime.now());
        multipleChoiceAnswer.setSkipped(false);
        multipleChoiceAnswer.setSelectedChoices(newDto.getSelectedChoicesIds().stream()
                .map(choiceId -> choiceService.findById(choiceId))
                .toList());


        try {
            var question = questionService.getQuestionById(newDto.getQuestionId());
            System.out.println("QuestionContent: " + question.getQuestionContent());
            multipleChoiceAnswer.setQuestion(question);
            question.addAnswer(multipleChoiceAnswer);
            save(multipleChoiceAnswer);
        } catch (EntityNotFoundException e) {
            logger.error("Failed to create multiple choice answer: " + e.getMessage());
            throw new RuntimeException("Failed to create multiple choice answer: " + e.getMessage());
        }
    }

    @Override
    @Transactional
    public void createSingleChoiceAnswer(NewSingleChoiceAnswerDTO newDto) {
        // Fetch the necessary data for creating a SingleChoiceAnswer
        SingleChoiceAnswer singleChoiceAnswer = new SingleChoiceAnswer();
        singleChoiceAnswer.setAnswerDateTime(LocalDateTime.now());
        singleChoiceAnswer.setSkipped(false);
        singleChoiceAnswer.setSelectedChoice(choiceService.findById(newDto.getSelectedChoicesId()));

        try {
            var question = questionService.getQuestionById(newDto.getQuestionId());
            singleChoiceAnswer.setQuestion(question);
            question.addAnswer(singleChoiceAnswer);
            save(singleChoiceAnswer);
        } catch (EntityNotFoundException e) {
            logger.error("Failed to create single choice answer: " + e.getMessage());
            throw new RuntimeException("Failed to create single choice answer: " + e.getMessage());
        }
    }

    @Override
    @Transactional
    public void createOpenAnswer(NewOpenAnswerDTO newDto) {
        // Fetch the necessary data for creating a SingleChoiceAnswer
        OpenAnswer openAnswer = new OpenAnswer();
        openAnswer.setAnswerDateTime(LocalDateTime.now());
        openAnswer.setSkipped(false);
        openAnswer.setTextAnswer(newDto.getAnswer());

        try {
            var question = questionService.getQuestionById(newDto.getQuestionId());
            openAnswer.setQuestion(question);
            question.addAnswer(openAnswer);
            save(openAnswer);
        } catch (EntityNotFoundException e) {
            logger.error("Failed to create open answer: " + e.getMessage());
            throw new RuntimeException("Failed to create open answer: " + e.getMessage());
        }
    }

    @Override
    @Transactional
    public void createYesNoAnswer(NewYesNoAnswerDTO newDto) {

        YesNoAnswer yesNoAnswer = new YesNoAnswer();
        yesNoAnswer.setAnswerDateTime(LocalDateTime.now());
        yesNoAnswer.setSkipped(false);
        yesNoAnswer.setSelectedChoice(newDto.getAnswer());

        try {
            var question = questionService.getQuestionById(newDto.getQuestionId());
            yesNoAnswer.setQuestion(question);
            question.addAnswer(yesNoAnswer);
            save(yesNoAnswer);
        } catch (EntityNotFoundException e) {
            logger.error("Failed to create yes/no answer: " + e.getMessage());
            throw new RuntimeException("Failed to create yes/no answer: " + e.getMessage());
        }
    }

    @Override
    @Transactional
    public void createScaleAnswer(NewScaleAnswerDTO newDto) {
        ScaleAnswer scaleAnswer = new ScaleAnswer();
        scaleAnswer.setAnswerDateTime(LocalDateTime.now());
        scaleAnswer.setSkipped(false);
        scaleAnswer.setAnswerValue(newDto.getAnswer());

        try {
            var question = questionService.getQuestionById(newDto.getQuestionId());
            scaleAnswer.setQuestion(question);
            question.addAnswer(scaleAnswer);
            save(scaleAnswer);
        } catch (EntityNotFoundException e) {
            logger.error("Failed to create scale answer: " + e.getMessage());
            throw new RuntimeException("Failed to create scale answer: " + e.getMessage());
        }
    }

    @Override
    @Transactional
    public void skipQuestion(Long questionId) {
        try {
            var question = questionService.getQuestionById(questionId);
          var answer =  createAnswerForQuestion(question);
          answer.setSkipped(true);
          answer.setAnswerDateTime(LocalDateTime.now());
          answer.setQuestion(question);
            question.addAnswer(answer);
            save(answer);
        } catch (EntityNotFoundException e) {
            logger.error("Failed to skip question: " + e.getMessage());
            throw new RuntimeException("Failed to skip question: " + e.getMessage());
        }

    }

    private Answer createAnswerForQuestion(Question question) {
        if (question instanceof MultipleChoiceQuestion) {
            return new MultipleChoiceAnswer();
        } else if (question instanceof SingleChoiceQuestion) {
            return new SingleChoiceAnswer();
        } else if (question instanceof ScaleQuestion) {
            return new ScaleAnswer();
        } else if (question instanceof YesNoQuestion) {
            return new YesNoAnswer();
        } else if (question instanceof OpenQuestion) {
            return new OpenAnswer();
        } else {
            // Return a generic answer if no specific type is required
            return new Answer() {};
        }
    }

    @Override
    @Transactional
    public List<Answer> findAnswersByQuestionId(Long id) {
        return answerRepository.findAnswersByQuestionId(id);
    }
}
