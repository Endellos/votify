package com.example.votify.domain.project;

import com.example.votify.domain.question.Question;
import jakarta.persistence.*;

import java.util.List;

@Entity
public class Flow {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private FlowType flowType;


    @OneToMany
    private List<Question> questionList;
    @OneToOne
    private Statement statement;

    @OneToMany
    private List<Notes> notes;
}
