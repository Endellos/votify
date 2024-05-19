package com.example.votify.service.contracts;

import com.example.votify.domain.question.YesNoQuestion;

import java.util.List;

public interface YesNoQuestionService {

    void deleteAllByFlowId(Long flowId);

    List<YesNoQuestion> findAllByFlowId(Long id);

    void deleteById(Long id);
}