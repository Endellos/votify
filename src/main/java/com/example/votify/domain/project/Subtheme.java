package com.example.votify.domain.project;
import com.example.votify.domain.idea.Proposal;
import com.example.votify.presentation.viewModels.SubthemeViewModel;
import jakarta.persistence.*;
import java.util.List;

/**
 * The Subtheme class represents a subtheme entity within the Votify application.
 * It includes attributes such as the subtheme's name, description, and its relationships with
 * other entities like projects, flows, and proposals.
 * the subthem is a subtopic like sport politics etc...
 * each subtheme has many flows that are questions about the subtheme
 */
@Entity
public class Subtheme {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    private String description;

//    Does statement go here?
//    Can a subtheme have more than one flow??
    @ManyToOne
    private Project project;

    @OneToMany(mappedBy = "subtheme", orphanRemoval = true)
    private List<Flow> flows;

    @OneToMany(mappedBy = "subtheme", orphanRemoval = true)
    private List<Proposal> proposals;



    public void addFlow(Flow flow) {
        flows.add(flow);
    }



    public Project getProject() {
        return project;
    }

    public void setProject(Project project) {
        this.project = project;
    }


    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public List<Flow> getFlows() {
        return flows;
    }

    public void setFlows(List<Flow> flows) {
        this.flows = flows;
    }

    public SubthemeViewModel fromDomain() {
        return new SubthemeViewModel(this.id, this.name);
    }

    public List<Proposal> getProposals() {
        return proposals;
    }

    public void setProposals(List<Proposal> proposals) {
        this.proposals = proposals;
    }
}
