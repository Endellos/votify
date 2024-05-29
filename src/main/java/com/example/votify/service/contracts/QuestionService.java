package com.example.votify.service.contracts;

import com.example.votify.presentation.dtos.questionDTOs.NewQuestionDTO;
import com.example.votify.presentation.dtos.questionDTOs.UpdateQuestionDTO;
import com.example.votify.domain.answer.Answer;
import com.example.votify.domain.question.Question;

import java.util.List;

public interface QuestionService {

    Question addNewQuestion(NewQuestionDTO questionDTO, Long flowId);

    Question getQuestionById(Long id);

    List<Question> getAllQuestions();

    void deleteQuestionById(Long id);


    void updateQuestion(UpdateQuestionDTO questionDTO);


    Question getQuestionWithAnswers(Long id);

    Question editQuestion(Question question);

    List<Question> getQuestionsPerFlowId(Long flowId);

    List<Answer> getAnswersForQuestionId(Long questionId);

}
