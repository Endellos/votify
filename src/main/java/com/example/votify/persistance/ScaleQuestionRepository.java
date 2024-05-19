package com.example.votify.persistance;

import com.example.votify.domain.question.ScaleQuestion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ScaleQuestionRepository extends JpaRepository<ScaleQuestion, Long> {
    void deleteAllByFlowId(Long flowId);

    List<ScaleQuestion> findAllByFlowId(Long id);

}
