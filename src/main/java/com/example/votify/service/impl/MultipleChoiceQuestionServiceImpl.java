package com.example.votify.service.impl;
import com.example.votify.domain.answer.Choice;
import com.example.votify.domain.answer.MultipleChoiceAnswer;
import com.example.votify.domain.question.MultipleChoiceQuestion;
import com.example.votify.persistance.MultipleChoiceQuestionRepository;
import com.example.votify.service.contracts.ChoiceService;
import com.example.votify.service.contracts.MultipleChoiceQuestionService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MultipleChoiceQuestionServiceImpl implements MultipleChoiceQuestionService {

    private final MultipleChoiceQuestionRepository multipleChoiceQuestionRepository;
    private final ChoiceService choiceService;

    public MultipleChoiceQuestionServiceImpl(MultipleChoiceQuestionRepository multipleChoiceQuestionRepository, ChoiceService choiceService) {
        this.multipleChoiceQuestionRepository = multipleChoiceQuestionRepository;
        this.choiceService = choiceService;
    }


////    when a method annotated with @Transactional is invoked, Spring ensures that a database transaction is started.
////    If the method completes successfully, the transaction is committed; if an exception is thrown, the transaction is rolled back.
//    @Transactional
    @Override
    public void deleteAllByFlowId(Long flowId) {

        List<MultipleChoiceQuestion> multipleChoiceQuestions = multipleChoiceQuestionRepository.findAllByFlowId(flowId);
        for (MultipleChoiceQuestion multipleChoiceQuestion : multipleChoiceQuestions) {
            for (Choice choice : multipleChoiceQuestion.getPossibleChoices()) {
                choiceService.deleteById(choice.getId());
            }
        }
////        deleting multiple choice answers
//        for (MultipleChoiceQuestion multipleChoiceQuestion : multipleChoiceQuestions) {
//            for (MultipleChoiceAnswer multipleChoiceAnswer : multipleChoiceQuestion.getAnswers()) {
//
//            }
//        }



        multipleChoiceQuestionRepository.deleteAllByFlowId(flowId);
    }


    @Override
    public List<MultipleChoiceQuestion> findAllByFlowId(Long flowId) {
        return multipleChoiceQuestionRepository.findAllByFlowId(flowId);
    }

    @Override
    public void deleteById(Long id) {
        multipleChoiceQuestionRepository.deleteById(id);
    }
}