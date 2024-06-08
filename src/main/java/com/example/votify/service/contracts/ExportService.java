package com.example.votify.service.contracts;
import com.example.votify.domain.question.*;

import java.util.List;
import java.util.Map;
import java.util.ArrayList;

public interface ExportService {

    List<MultipleChoiceQuestion> retrieveMultipleChoiceQuestions(Long flowId);

    List<SingleChoiceQuestion> retrieveSingleChoiceQuestions(Long flowId);

    List<OpenQuestion> retrieveOpenQuestions(Long flowId);

    List<ScaleQuestion> retrieveScaleQuestions(Long flowId);

    List<YesNoQuestion> retrieveYesNoQuestions(Long flowId);

    Map<String, Map<String, Integer>> getMultipleChoiceQuestionStatistics(Long flowId);

    void addMultipleChoiceQuestionsToTheTextFileToDownloadedInOsDownload(Long flowId);

    Map<String, ArrayList<String>> anOpenQuestionWithAllOfItsAnswers(Long flowId);

    void addOpenQuestionsToTheTextFileToDownloadedInOsDownload(Long flowId);

    Map<String, Map<String, Integer>> getYesNoQuestionsStatistics(Long flowId);

    void addYesNoQuestionsToTheTextFileToDownloadedInOsDownload(Long flowId);

    Map<String, Map<Integer, Integer>> getScaleQuestionStatistics(Long flowId);

    void addScaleQuestionsToTheTextFileToDownloadedInOsDownload(Long flowId);

    Map<String, Map<String, Integer>> getSingleChoiceQuestions(Long flowId);

    void addSingleChoiceQuestionsToTheTextFileToDownloadedInOsDownload(Long flowId);

    void export(Long flowId);
}
