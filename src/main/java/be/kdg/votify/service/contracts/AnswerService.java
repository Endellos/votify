package be.kdg.votify.service.contracts;

import be.kdg.votify.domain.answer.Answer;
import be.kdg.votify.presentation.dtos.answerDTOs.*;

import java.util.List;

public interface AnswerService {

    Answer createAnswer(Answer answer);

    Answer getAnswerById(Long id);

    Answer getAnswerByQuestionId(Long questionId);

    List<Answer> getAllAnswer();

    Answer save(Answer answer);

    void createMultipleChoiceAnswer(NewMultipleChoiceAnswerDTO newDto);
    void createSingleChoiceAnswer(NewSingleChoiceAnswerDTO newDto);

    void createOpenAnswer(NewOpenAnswerDTO newDto);
    void createYesNoAnswer(NewYesNoAnswerDTO newDto);
    void createScaleAnswer(NewScaleAnswerDTO newDto);


}
