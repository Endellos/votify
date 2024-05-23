package com.example.votify.service.impl;

import com.example.votify.domain.answer.*;
import com.example.votify.domain.question.MultipleChoiceQuestion;
import com.example.votify.domain.question.Question;
import com.example.votify.domain.question.YesNoQuestion;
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
        System.out.println(newDto);
        if (newDto.getIsSkipped() == 1) {
            System.out.println("I am here");
            multipleChoiceAnswer.setSkipped(true);
        } else {
            System.out.println("No i am here");
            multipleChoiceAnswer.setSkipped(false);
            multipleChoiceAnswer.setSelectedChoices(newDto.getSelectedChoicesIds().stream()
                    .map(choiceId -> choiceService.findById(choiceId))
                    .toList());
        }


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
        if (newDto.getIsSkipped() == 1) {
            singleChoiceAnswer.setSkipped(true);
        } else {
            singleChoiceAnswer.setSkipped(false);
            singleChoiceAnswer.setSelectedChoice(choiceService.findById(newDto.getSelectedChoicesId()));
        }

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
        if (newDto.getIsSkipped() == 1) {
            openAnswer.setSkipped(true);
        } else {
            openAnswer.setSkipped(false);
            openAnswer.setTextAnswer(newDto.getAnswer());
        }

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
        if (newDto.getIsSkipped() == 1) {
            yesNoAnswer.setSkipped(true);
        } else {
            yesNoAnswer.setSkipped(false);
            yesNoAnswer.setSelectedChoice(newDto.getAnswer());
        }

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
        if (newDto.getIsSkipped() == 1) {
            scaleAnswer.setSkipped(true);
        } else {
            scaleAnswer.setSkipped(false);
            scaleAnswer.setAnswerValue(newDto.getAnswer());
        }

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


}
