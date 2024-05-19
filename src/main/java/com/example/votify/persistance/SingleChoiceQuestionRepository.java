package com.example.votify.persistance;

import com.example.votify.domain.question.SingleChoiceQuestion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface SingleChoiceQuestionRepository extends JpaRepository<SingleChoiceQuestion, Long> {

    List<SingleChoiceQuestion> findByFlowId(Long flowId);

    List<SingleChoiceQuestion> findAllByFlow_Id(Long id);
}