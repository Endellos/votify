package com.example.votify.persistance;

import com.example.votify.domain.question.OpenQuestion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
@Repository
public interface OpenQuestionRepository extends JpaRepository<OpenQuestion, Long> {

    @Query("SELECT o FROM OpenQuestion o WHERE o.flow = ?1")
    List<OpenQuestion> findByFlowId(Long flowId);

    void deleteAllByFlowId(Long flowId);

    List<OpenQuestion> findAllByFlowId(Long id);
}
