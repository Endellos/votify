package com.example.votify.domain.project;

import jakarta.persistence.*;

@Entity
public class Subtheme {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    private String description;

//    Does statement go here?
    @OneToOne
    private Statement statement;


//    Can a subtheme have more than one flow??
    @OneToOne
    @JoinColumn(name = "flow_id")
    private Flow flow;

    public Flow getFlow() {
        return flow;
    }

    public void setFlow(Flow flow) {
        this.flow = flow;
    }
}
