package com.example.votify.domain.idea;

import com.example.votify.domain.project.Subtheme;
import jakarta.persistence.*;

import java.time.LocalDateTime;
import java.util.List;

@Entity
public class Proposal {

    @Id
    private Long id;
    @OneToOne
    private ContactInfo contactInfo;
    private String description;

    @Enumerated(EnumType.STRING)
    private ProposalStatus proposalStatus;

    private LocalDateTime dateTime;

    private String image;

    private String video;

    @ManyToOne
    private Subtheme subtheme;

    private int likeNumber;

    @OneToMany
    private List<Comment> comments;

    @OneToMany
    private List<Report> reports;

    public Proposal() {
    }
}
