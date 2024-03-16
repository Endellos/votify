package com.example.votify.service.Impl;

import com.example.votify.domain.answer.Answer;
import com.example.votify.domain.question.*;
import com.example.votify.persistance.QuestionRepository;
import com.example.votify.presentation.dtos.questionDTOs.NewQuestionDTO;
import com.example.votify.service.contracts.QuestionService;
import org.hibernate.annotations.DialectOverride;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.swing.plaf.PanelUI;
import java.sql.SQLException;
import java.util.List;

@Service
public class QuestionServiceImpl implements QuestionService {
    private final QuestionRepository questionRepository;
    private final ModelMapper modelMapper;


    @Autowired
    public QuestionServiceImpl(QuestionRepository questionRepository, ModelMapper modelMapper) {
        this.questionRepository = questionRepository;
        this.modelMapper = modelMapper;
    }


    @Override
    public Question addNewQuestion(NewQuestionDTO questionDTO) {
        Question question;
        if (questionDTO.getQuestionType().equals("SingleChoice")) {
            question = modelMapper.map(questionDTO, SingleChoiceQuestion.class);
        } else if (questionDTO.getQuestionType().equals("MultipleChoice")) {
            question = modelMapper.map(questionDTO, MultipleChoiceQuestion.class);
        } else if (questionDTO.getQuestionType().equals("Scale")) {
            question = modelMapper.map(questionDTO, ScaleQuestion.class);
        } else if (questionDTO.getQuestionType().equals("Yes/No")) {
            question = modelMapper.map(questionDTO, ScaleQuestion.class);
        } else {
            question = modelMapper.map(questionDTO, OpenQuestion.class);
        }
        try {
            return questionRepository.save(question);
        } catch (Exception e) {
            return null;
        }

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

    //edit question in case of a mistake in the content of the question
    @Override
    public Question editQuestion(Question question) {
        return questionRepository.save(question);
    }
}
