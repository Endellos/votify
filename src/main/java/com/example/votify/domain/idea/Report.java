package com.example.votify.domain.idea;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;

@Entity
public class Report {

    @Id
    private Long id;

    @ManyToOne
    private Proposal proposal;
    private ReportReason reportReason;

}
