package com.example.votify.persistance;

import com.example.votify.domain.answer.Choice;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ChoiceRepository extends JpaRepository<Choice, Long> {
    List<Choice> findAllByQuestionId(Long qi);
    void deleteAllByQuestionId(Long qi);






}
