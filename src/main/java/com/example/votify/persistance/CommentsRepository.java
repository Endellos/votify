package com.example.votify.persistance;

import com.example.votify.domain.idea.Comment;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CommentsRepository extends JpaRepository<Comment, Long> {

    List<Comment> findCommentByProposalId(Long proposal_id);

}
