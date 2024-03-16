package com.example.votify.service.contracts;

import com.example.votify.domain.answer.Answer;
import com.example.votify.domain.question.Question;
import com.example.votify.presentation.dtos.questionDTOs.NewQuestionDTO;

import java.util.List;

public interface QuestionService {

    Question addNewQuestion(NewQuestionDTO questionDTO);

    Question getQuestionById(Long id);

    List<Question> getAllQuestions();

    void delateQuestionById(Long id);

    Answer getAnswerForThisQuestion(Question question);

    Question editQuestion(Question question);

}
