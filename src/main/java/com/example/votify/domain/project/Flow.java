package com.example.votify.domain.project;

import com.example.votify.domain.question.Question;
import com.example.votify.domain.session.InstallationFlow;
import com.example.votify.presentation.viewModels.FlowViewModel;
import jakarta.persistence.*;

import java.util.List;
import java.util.Objects;

@Entity
public class Flow {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    @Enumerated
    private FlowType flowType;

    @OneToMany(fetch = FetchType.LAZY, orphanRemoval = true)
    private List<Question> questionList;

    @OneToOne(fetch = FetchType.LAZY)
    private Statement statement;

    @ManyToOne
    private Subtheme subtheme;

    @OneToMany(mappedBy = "flow", orphanRemoval = true)
    private List<InstallationFlow> installations;

    public List<InstallationFlow> getInstallations() {
        return installations;
    }

    public void setInstallations(List<InstallationFlow> installations) {
        this.installations = installations;
    }

    private boolean isEnabeld;

    private boolean isPaused;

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

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public boolean isEnabeld() {
        return isEnabeld;
    }

    public void setEnabeld(boolean enabeld) {
        isEnabeld = enabeld;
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


    public boolean isPaused() {
        return isPaused;
    }

    public void setPaused(boolean paused) {
        isPaused = paused;
    }

    @Override
    public String toString() {
        return "Flow{" +
                "id=" + id +
                ", flowType=" + flowType +
                ", statement=" + statement +
                ", notes=" +
                ", isEnabeld=" + isEnabeld +
                ", isPaused=" + isPaused +
                '}';
    }

    public FlowViewModel fromDomain() {
        return new FlowViewModel(this.id, this.flowType, this.name);
    }
}
