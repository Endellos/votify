package com.example.votify.service.impl;

import com.example.votify.domain.answer.Answer;
import com.example.votify.domain.question.Question;
import com.example.votify.persistance.AnswerRepository;
import com.example.votify.service.contracts.AnswerService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AnswerServiceImpl implements AnswerService {

    private final AnswerRepository answerRepository;

    public AnswerServiceImpl(AnswerRepository answerRepository) {
        this.answerRepository = answerRepository;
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
    public Answer getAnswerByQuestion(Question question) {
        return null;
    }

    @Override
    public List<Answer> getAllAnswer() {
        return null;
    }
}
