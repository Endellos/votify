package com.example.votify.service.impl;

import com.example.votify.domain.answer.Answer;
import com.example.votify.domain.answer.MultipleChoiceAnswer;
import com.example.votify.domain.question.MultipleChoiceQuestion;
import com.example.votify.domain.question.Question;
import com.example.votify.persistance.AnswerRepository;
import com.example.votify.presentation.dtos.answerDTOs.NewMultipleChoiceAnswerDTO;
import com.example.votify.service.contracts.AnswerService;
import com.example.votify.service.contracts.ChoiceService;
import com.example.votify.service.contracts.QuestionService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class AnswerServiceImpl implements AnswerService {

    private final AnswerRepository answerRepository;
    private final QuestionService questionService;

    private final ChoiceService choiceService;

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

    @Transactional
    public void createMultipleChoiceAnswer(NewMultipleChoiceAnswerDTO newDto) {
        // Fetch the necessary data for creating a MultipleChoiceAnswer
        MultipleChoiceAnswer multipleChoiceAnswer = new MultipleChoiceAnswer();
        multipleChoiceAnswer.setAnswerDateTime(LocalDateTime.now());
        multipleChoiceAnswer.setSkipped(false);
        multipleChoiceAnswer.setSelectedChoices(newDto.getSelectedChoicesIds().stream()
                .map(choiceId -> choiceService.findById(choiceId))
                .toList());

        var question = questionService.getQuestionById(newDto.getQuestionId());
        multipleChoiceAnswer.setQuestion( question);
        question.addAnswer(multipleChoiceAnswer);
//        questionService.save(question);
        save(multipleChoiceAnswer);
    }

}
