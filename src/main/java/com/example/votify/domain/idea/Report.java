package com.example.votify.domain.idea;

import jakarta.persistence.*;

@Entity
public class Report {

    @Id
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    private Proposal proposal;
    private ReportReason reportReason;

}
