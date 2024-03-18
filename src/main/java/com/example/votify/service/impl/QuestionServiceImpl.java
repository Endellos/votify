<<<<<<< HEAD:src/main/java/com/example/votify/service/Impl/QuestionServiceImpl.java
package com.example.votify.service.Impl;

import com.example.votify.domain.answer.Answer;
import com.example.votify.domain.project.Flow;
import com.example.votify.domain.question.*;
import com.example.votify.persistance.FlowRepository;
=======
package com.example.votify.service.impl;
import com.example.votify.domain.answer.Answer;
import com.example.votify.domain.question.Question;
>>>>>>> origin/createProject:src/main/java/com/example/votify/service/impl/QuestionServiceImpl.java
import com.example.votify.persistance.QuestionRepository;
import com.example.votify.presentation.dtos.questionDTOs.NewQuestionDTO;
import com.example.votify.presentation.dtos.questionDTOs.UpdateQuestionDTO;
import com.example.votify.service.contracts.QuestionService;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class QuestionServiceImpl implements QuestionService {
    private final QuestionRepository questionRepository;
    private final FlowRepository flowRepository;
    private final ModelMapper modelMapper;


    @Autowired
    public QuestionServiceImpl(QuestionRepository questionRepository, FlowRepository flowRepository, ModelMapper modelMapper) {
        this.questionRepository = questionRepository;
        this.flowRepository = flowRepository;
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
            Flow flow = flowRepository.getFlowById(questionDTO.getFlowId()).orElse(null);
            question.setFlow(flow);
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
    public void deleteQuestionById(Long id) {
        questionRepository.deleteById(id);
    }

<<<<<<< HEAD:src/main/java/com/example/votify/service/Impl/QuestionServiceImpl.java
    @Override
    public void updateQuestion(UpdateQuestionDTO questionDTO) {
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
            Flow flow = flowRepository.getFlowById(questionDTO.getFlowId()).orElse(null);
            question.setFlow(flow);
            question.setId(question.getId());
            questionRepository.save(question);
        } catch (Exception ignored) {
        }
    }

=======
>>>>>>> origin/createProject:src/main/java/com/example/votify/service/impl/QuestionServiceImpl.java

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
