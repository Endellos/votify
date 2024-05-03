package com.example.votify.presentation.dtos.answerDTOs;
import com.example.votify.domain.answer.Choice;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDateTime;
import java.util.List;

public class NewMultipleChoiceAnswer {

    private Long questionId;

    private List<Long> selectedChoicesIds;


    public Long getQuestionId() {
        return questionId;
    }

    public void setQuestionId(Long questionId) {
        this.questionId = questionId;
    }

    public List<Long> getSelectedChoicesIds() {
        return selectedChoicesIds;
    }

    public void setSelectedChoicesIds(List<Long> selectedChoicesIds) {
        this.selectedChoicesIds = selectedChoicesIds;
    }
}
