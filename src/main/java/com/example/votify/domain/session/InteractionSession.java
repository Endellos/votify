package com.example.votify.domain.session;
import com.example.votify.domain.project.Flow;
import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;


/**
 * this class represents an interaction session within an installation.
 * Includes details such as start time, end time, associated notes, and related flows.
 */
@Entity
//not to be confused with the Session
public class InteractionSession {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Long id;

    @ManyToOne
    private Installation installation;

    private LocalDateTime startTime;
    private LocalDateTime endTime;
    @OneToOne
    private Notes notes;


    @ManyToMany
    @JoinTable(
            name = "interaction_session_flow",
            joinColumns = @JoinColumn(name = "interaction_session_id"),
            inverseJoinColumns = @JoinColumn(name = "flow_id")
    )
    private List<Flow> flows = new ArrayList<>();




    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Installation getInstallation() {
        return installation;
    }

    public void setInstallation(Installation installation) {
        this.installation = installation;
    }

    public LocalDateTime getStartTime() {
        return startTime;
    }

    public void setStartTime(LocalDateTime startTime) {
        this.startTime = startTime;
    }

    public LocalDateTime getEndTime() {
        return endTime;
    }

    public void setEndTime(LocalDateTime endTime) {
        this.endTime = endTime;
    }

    public Notes getNotes() {
        return notes;
    }

    public void setNotes(Notes notes) {
        this.notes = notes;
    }

    public List<Flow> getFlows() {
        return flows;
    }

    public void setFlows(List<Flow> flows) {
        this.flows = flows;
    }

    public void addFlow(Flow flow) {
        if(!flows.contains(flow)) {
            flows.add(flow);
        }
    }

}
