package com.example.votify.persistance;
import com.example.votify.domain.answer.Answer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface AnswerRepository extends JpaRepository<Answer, Long> {

    @Query("SELECT a FROM Answer a WHERE a.question.id = :questionId")
    Optional<List<Answer>> getAnswersByQuestionId(Long questionId);


//     find answer by question id
    @Query("SELECT a FROM Answer a WHERE a.question.id = :questionId")
    Optional<Answer> findAnswerByQuestionId(Long questionId);

    List<Answer> findAnswersByQuestionId(Long id);
}
