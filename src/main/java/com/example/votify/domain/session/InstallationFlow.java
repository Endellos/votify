package com.example.votify.domain.session;

import com.example.votify.domain.project.Flow;
import jakarta.persistence.*;

@Entity
@Table(
        name = "installation_flows",
        uniqueConstraints = {
                @UniqueConstraint(columnNames = {"flows_id", "installation_id"})
        }
)
public class InstallationFlow {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne(optional = false)
    @JoinColumn(name = "installation_id")
    private Installation installation;
    @ManyToOne(optional = false, fetch = FetchType.EAGER)
    @JoinColumn(name = "flows_id")
    private Flow flow;

    public InstallationFlow() {
    }

    public InstallationFlow(Installation installation, Flow flow) {
        this.installation = installation;
        this.flow = flow;
    }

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

    public Flow getFlow() {
        return flow;
    }

    public void setFlow(Flow flow) {
        this.flow = flow;
    }
}
