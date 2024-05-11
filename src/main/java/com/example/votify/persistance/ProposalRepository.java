package com.example.votify.persistance;
import com.example.votify.domain.idea.Proposal;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ProposalRepository extends JpaRepository<Proposal, Long>{


    List<Proposal> findAllByProjectId(Long project_id);



}