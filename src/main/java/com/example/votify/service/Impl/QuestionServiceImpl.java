package com.example.votify.service.Impl;
import com.example.votify.domain.answer.Answer;
import com.example.votify.domain.question.MultipleChoiceQuestion;
import com.example.votify.domain.question.Question;
import com.example.votify.persistance.QuestionRepository;
import com.example.votify.service.contracts.QuestionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.function.ToDoubleBiFunction;

@Service
public class QuestionServiceImpl implements QuestionService {

    private final QuestionRepository questionRepository;

    @Autowired
    public QuestionServiceImpl(QuestionRepository questionRepository) {
        this.questionRepository = questionRepository;
    }


    @Override
    public Question createQuestion(Question question) {
        return questionRepository.save(question);
    }

    @Override
    public Question getQuestionById(Long id) {
        return questionRepository.findById(id).get();
    }


    @Override
    public List<Question> getAllQuestions() {
        return questionRepository.findAll();
    }


    @Override
    public void delateQuestionById(Long id) {
        questionRepository.deleteById(id);
    }

    
    @Override
    public Answer getAnswerForThisQuestion(Question question) {
        return null;
    }
}
