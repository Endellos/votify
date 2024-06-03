package com.example.votify.domain.project;

import com.example.votify.domain.question.Question;
import com.example.votify.domain.session.InstallationFlow;
import com.example.votify.domain.session.InteractionSession;
import com.example.votify.presentation.viewModels.FlowViewModel;
import jakarta.persistence.*;

import java.util.List;
import java.util.Objects;

/**
 * The Flow class represents a flow entity within the Votify application. It includes
 * attributes such as the flow's name, type, and status (active or inactive). The class
 * establishes relationships with other entities including a list of questions, a statement,
 * a subtheme, and a list of installations associated with the flow. it is one of the most
 *  important parts of the application because it holds the question that the user is going to answer
 */

@Entity
public class Flow {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "flow_id")
    private Long id;

    private String name;
    @Enumerated(EnumType.STRING)
    private FlowType flowType;


    @OneToMany(fetch = FetchType.LAZY, orphanRemoval = true, mappedBy = "flow")
    private List<Question> questionList;

    @OneToOne(fetch = FetchType.LAZY, mappedBy = "flow", orphanRemoval = true)
    private Statement statement;

    @ManyToOne
    private Subtheme subtheme;

    @OneToMany(mappedBy = "flow", orphanRemoval = true)
    private List<InstallationFlow> installations;

    @ManyToMany(mappedBy = "flows", fetch = FetchType.EAGER, cascade = CascadeType.ALL)
    private List<InteractionSession> interactionSessions;

    private boolean isActive;

    public List<InstallationFlow> getInstallations() {
        return installations;
    }

    public void setInstallations(List<InstallationFlow> installations) {
        this.installations = installations;
    }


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

    @Override
    public String toString() {
        return "Flow{" +
                "id=" + id +
                ", flowType=" + flowType +
                ", statement=" + statement +
                ", notes=" +
                ", isActive=" + isActive +
                '}';
    }

    public FlowViewModel fromDomain() {
        return new FlowViewModel(this.id, this.flowType, this.name, this.isActive);
    }

    public List<InteractionSession> getInteractionSessions() {
        return interactionSessions;
    }

    public void setInteractionSessions(List<InteractionSession> interactionSessions) {
        this.interactionSessions = interactionSessions;
    }

    public void addInteractionSession(InteractionSession interactionSession) {
        if(!interactionSessions.contains(interactionSession)) {
            interactionSessions.add(interactionSession);
        }
    }

    public void removeInteractionSession() {
        interactionSessions.clear();
    }
}
