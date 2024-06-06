package com.example.votify.domain.question;


import com.example.votify.domain.answer.Answer;
import com.example.votify.domain.answer.ScaleAnswer;
import jakarta.persistence.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
/**
 * this class is an abstract question in the Votify application.
 * This class is designed to be inherited by specific types of questions.
 * It includes fields for ID, content, and the associated flow.
 */
//Always 5 options
@Entity
public class ScaleQuestion extends Question{


//    Map so that we have the ordinal and the text can be customised
    @ElementCollection
    @CollectionTable(name = "scale_options", joinColumns = @JoinColumn(name = "question_id"))
    @MapKeyColumn(name = "option_number")
    @Column(name = "option_text")
    private Map<Integer, String> scale;
    @OneToMany(fetch = FetchType.EAGER)
    private List<ScaleAnswer> answers;


    public ScaleQuestion() {
        super();
    }

    @Override
    public void addAnswer(Answer answer) {
        ScaleAnswer scaleAnswer = (ScaleAnswer) answer;
        if(answers == null){
            answers = List.of(scaleAnswer);
        }else{
            answers.add(scaleAnswer);
        }
    }


    public Map<Integer, String> getScale() {
        return scale;
    }



    public void setScale(int numberOfOptions, List<String> optionTitles) {
        scale = new HashMap<>();

        for (int i = 0; i < numberOfOptions; i++) {
            if (i < optionTitles.size()) {
                scale.put(i, optionTitles.get(i));
            }
        }

    }

    public List<ScaleAnswer> getAnswers() {
        return answers;
    }

    public void setAnswers(List<ScaleAnswer> answers) {
        this.answers = answers;
    }
    @Override
    public List<Answer> getGenericAnswers() {
        return getAnswers().stream().map(answer -> (Answer) answer).toList();
    }

    @Override
    public String getQuestionType() {
        return "Scale";
    }
}
