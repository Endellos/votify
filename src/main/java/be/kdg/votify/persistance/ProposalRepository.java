package com.example.votify.persistance;
import com.example.votify.domain.idea.Proposal;
import org.springframework.data.jpa.repository.JpaRepository;
public interface ProposalRepository extends JpaRepository<Proposal, Long>{}