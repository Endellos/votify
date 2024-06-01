package com.example.votify.service.contracts;
import com.example.votify.domain.question.*;


import java.util.List;

public interface ExportService {

    List<MultipleChoiceQuestion> retrieveMultipleChoiceQuestions(Long flowId);


    List<SingleChoiceQuestion> retrieveSingleChoiceQuestions(Long flowId);
    List<OpenQuestion> retrieveOpenQuestions(Long flowId);

    List<ScaleQuestion> retrieveScaleQuestions(Long flowId);
    List<YesNoQuestion> retrieveYesNoQuestions(Long flowId);


    // exporting and appending the multiple choice questions and their answers to the csv file
    void processMultipleChoiceQuestionsAndExportAsCsv(List<MultipleChoiceQuestion> multipleChoiceQuestions,
                                                      String fileName);

    void export(Long flowId);
}
