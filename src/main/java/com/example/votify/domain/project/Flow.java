package com.example.votify.domain.project;

import com.example.votify.domain.question.Question;
import com.example.votify.presentation.viewModels.FlowViewModel;
import jakarta.persistence.*;

import java.util.List;
import java.util.Objects;

@Entity
public class Flow {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated
    private FlowType flowType;


    @OneToMany(fetch = FetchType.EAGER)
    private List<Question> questionList;

    @OneToOne
    private Statement statement;
    @OneToMany
    private List<Notes> notes;
    @ManyToOne
    private Subtheme subtheme;


    private boolean isActive;

    public Flow() {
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

    public boolean isActive() {
        return isActive;
    }

    public void setActive(boolean active) {
        isActive = active;
    }

    public void addQuestion(Question question) {
        this.questionList.add(question);
    }

    public void addStatement(Statement statement) {
        this.statement = statement;
    }

    public Subtheme getSubtheme() {
        return subtheme;
    }

    public void setSubtheme(Subtheme subtheme) {
        this.subtheme = subtheme;
    }



    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Flow flow)) return false;
        return Objects.equals(getId(), flow.getId());
    }

    @Override
    public int hashCode() {
        return Objects.hash(getId());
    }
    public FlowViewModel fromDomain(Flow flow){
        return new FlowViewModel(flow.getId(), flow.getFlowType());
    }

    @Override
    public String toString() {
        return "Flow{" +
                "id=" + id +
                ", flowType=" + flowType +
                ", questionList=" + questionList +
                ", statement=" + statement +
                ", notes=" + notes +
                ", isActive=" + isActive +
                '}';
    }
}
