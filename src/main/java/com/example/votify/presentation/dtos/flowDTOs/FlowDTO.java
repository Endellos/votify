package com.example.votify.presentation.dtos.flowDTOs;
import com.example.votify.domain.project.*;
import com.example.votify.domain.question.Question;
import jakarta.validation.constraints.*;
import java.util.List;
public class FlowDTO {

    @NotNull
    private FlowType flowType;
    private List<Question> questionList;
    private Statement statement;
    private List<Notes> notes;

    public FlowDTO(FlowType flowType, List<Question> questionList, Statement statement, List<Notes> notes) {
        this.flowType = flowType;
        this.questionList = questionList;
        this.statement = statement;
        this.notes = notes;
    }

    public FlowType getFlowType() {
        return flowType;
    }

    public void setFlowType(FlowType flowType) {
        this.flowType = flowType;
    }

    public List<Question> getQuestionList() {
        return questionList;
    }

    public void setQuestionList(List<Question> questionList) {
        this.questionList = questionList;
    }

    public Statement getStatement() {
        return statement;
    }

    public void setStatement(Statement statement) {
        this.statement = statement;
    }

    public List<Notes> getNotes() {
        return notes;
    }

    public void setNotes(List<Notes> notes) {
        this.notes = notes;
    }
}
