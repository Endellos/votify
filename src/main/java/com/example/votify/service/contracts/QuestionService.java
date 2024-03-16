package com.example.votify.service.contracts;
import com.example.votify.domain.answer.Answer;
import com.example.votify.domain.question.Question;

import java.util.List;
public interface QuestionService {

    Question createQuestion(Question question);
    Question getQuestionById(Long id);
    List<Question> getAllQuestions();
    void delateQuestionById(Long id);
    Answer getAnswerForThisQuestion(Question question);
    Question editQuestion(Question question);

}
