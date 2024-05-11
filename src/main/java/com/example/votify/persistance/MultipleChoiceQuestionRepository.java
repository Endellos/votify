package com.example.votify.persistance;

import com.example.votify.domain.question.MultipleChoiceQuestion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MultipleChoiceQuestionRepository extends JpaRepository<MultipleChoiceQuestion, Long> {

    @Query("SELECT mcq FROM MultipleChoiceQuestion mcq WHERE mcq.flow.id = :flowId")
    List<MultipleChoiceQuestion> findByFlowId(Long flowId);

    void deleteAllByFlowId(Long flowId);

    List<MultipleChoiceQuestion> findAllByFlowId(Long flowId);

}
