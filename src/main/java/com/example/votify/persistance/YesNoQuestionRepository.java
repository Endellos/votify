package com.example.votify.persistance;
import com.example.votify.domain.question.YesNoQuestion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface YesNoQuestionRepository extends JpaRepository<YesNoQuestion, Long> {

    @Query("SELECT q FROM YesNoQuestion q WHERE q.flow.id = ?1")
    List<YesNoQuestion> findAllByFlowId(Long flowId);

    void deleteAllByFlow_Id(Long flowId);

    List<YesNoQuestion> findByFlowId(Long flowId);
}