package com.example.votify.persistance;
import com.example.votify.domain.question.Question;
import com.example.votify.domain.question.ScaleQuestion;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface QuestionRepository extends JpaRepository<Question, Long> {
    List<Question> findByFlow_Id(Long id);


    List<ScaleQuestion> findAllByFlowId(Long id);



}
