package com.example.votify.presentation.viewModels;

import com.example.votify.domain.project.FlowType;
import com.example.votify.domain.question.Question;

import java.util.List;

public class FlowViewModel {
    private FlowType flowType;
    private List<Question> questions;

    public FlowType getFlowType() {
        return flowType;
    }

    public void setFlowType(FlowType flowType) {
        this.flowType = flowType;
    }

    public List<Question> getQuestions() {
        return questions;
    }

    public void setQuestions(List<Question> questions) {
        this.questions = questions;
    }
}
