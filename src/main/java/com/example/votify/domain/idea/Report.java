package com.example.votify.domain.idea;

import jakarta.persistence.*;
/**
 * this class called report is  a report associated with a proposal.
 * Includes fields for ID, associated proposal, and the reason for the report.
 */
@Entity
public class Report {

    @Id
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    private Proposal proposal;
    private ReportReason reportReason;

}
