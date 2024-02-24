package com.example.votify.domain.idea;

import java.time.LocalDateTime;

public class Proposal {

    private Long id;
    private String description;

    private ProposalStatus proposalStatus;

    private LocalDateTime dateTime;

    private String image;

    private String video;
}
