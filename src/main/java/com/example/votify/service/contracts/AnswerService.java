package com.example.votify.service.contracts;

import com.example.votify.domain.answer.Answer;
import com.example.votify.domain.question.Question;

import java.util.List;

public interface AnswerService {

    Answer createAnswer(Answer answer);
    Answer getAnswerById(Long id);
    Answer getAnswerByQuestion(Question question);
    List<Answer> getAllAnswer();


}
