package com.example.votify.service.contracts;

import com.example.votify.domain.question.*;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface ExportService {

    List<MultipleChoiceQuestion> retrieveMultipleChoiceQuestions(Long flowId);
    void processMultipleChoiceQuestionsAndExortAsCsv(List<MultipleChoiceQuestion> multipleChoiceQuestions, String fileName);


    List<SingleChoiceQuestion> retrieveSingleChoiceQuestions(Long flowId);
    List<OpenQuestion> retrieveOpenQuestions(Long flowId);
    List<ScaleQuestion> retrieveScaleQuestions(Long flowId);
    List<YesNoQuestion> retrieveYesNoQuestions(Long flowId);


    void export(Long flowId);
}
