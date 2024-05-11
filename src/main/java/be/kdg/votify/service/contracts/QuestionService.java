package be.kdg.votify.service.contracts;

import be.kdg.votify.presentation.dtos.questionDTOs.NewQuestionDTO;
import be.kdg.votify.presentation.dtos.questionDTOs.UpdateQuestionDTO;
import be.kdg.votify.domain.answer.Answer;
import be.kdg.votify.domain.question.Question;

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
