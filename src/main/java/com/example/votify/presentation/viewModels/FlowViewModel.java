package com.example.votify.presentation.viewModels;

import com.example.votify.domain.project.FlowType;
import com.example.votify.domain.question.Question;

import java.util.List;

public class FlowViewModel {
    private Long id;
    private FlowType flowType;
    private List<Question> questions;

    public FlowViewModel() {
    }

    public FlowViewModel(Long id, FlowType flowType) {
        this.id = id;
        this.flowType = flowType;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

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

    @Override
    public String toString() {
        return "FlowViewModel{" +
                "id=" + id +
                ", flowType=" + flowType +
                ", questions=" + questions +
                '}';
    }
}
