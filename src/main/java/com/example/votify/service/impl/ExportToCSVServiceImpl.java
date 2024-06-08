package com.example.votify.service.impl;

import com.example.votify.domain.answer.*;
import com.example.votify.domain.project.Flow;
import com.example.votify.domain.question.*;
import com.example.votify.persistance.FlowRepository;
import com.example.votify.service.contracts.*;
import jakarta.transaction.Transactional;
import org.slf4j.Logger;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;


@Service
public class ExportToCSVServiceImpl implements ExportService {

    private final FlowRepository flowRepository;
    private final MultipleChoiceQuestionService multipleChoiceQuestionService;
    private final Logger logger = org.slf4j.LoggerFactory.getLogger(ExportToCSVServiceImpl.class);
    private final OpenQuestionService openQuestionService;
    private final ScaleQuestionService scaleQuestionService;
    private final SingleChoiceQuestionService singleChoiceQuestionService;
    private final YesNoQuestionService yesNoQuestionService;

    private static StringBuilder theTextFileToDownloadedInOsDownload = new StringBuilder();

    public ExportToCSVServiceImpl(FlowRepository flowRepository,
                                  MultipleChoiceQuestionService multipleChoiceQuestionService,
                                  OpenQuestionService openQuestionService,
                                  ScaleQuestionService scaleQuestionService,
                                  SingleChoiceQuestionService singleChoiceQuestionService,
                                  YesNoQuestionService yesNoQuestionService) {
        this.flowRepository = flowRepository;
        this.multipleChoiceQuestionService = multipleChoiceQuestionService;
        this.openQuestionService = openQuestionService;
        this.scaleQuestionService = scaleQuestionService;
        this.singleChoiceQuestionService = singleChoiceQuestionService;
        this.yesNoQuestionService = yesNoQuestionService;
    }


    @Override
    public List<MultipleChoiceQuestion> retrieveMultipleChoiceQuestions(Long flowId) {
        return multipleChoiceQuestionService.findAllByFlowId(flowId);
    }

    @Override
    public List<SingleChoiceQuestion> retrieveSingleChoiceQuestions(Long flowId) {
        return singleChoiceQuestionService.findAllByFlowId(flowId);
    }

    @Override
    public List<OpenQuestion> retrieveOpenQuestions(Long flowId) {
        return openQuestionService.findAllByFlowId(flowId);
    }

    @Override
    public List<ScaleQuestion> retrieveScaleQuestions(Long flowId) {
        return scaleQuestionService.findAllByFlowId(flowId);
    }

    @Override
    public List<YesNoQuestion> retrieveYesNoQuestions(Long flowId) {
        return yesNoQuestionService.findAllByFlowId(flowId);
    }


    public Map<String, Map<String, Integer>> getMultipleChoiceQuestionStatistics(Long flowId) {
        // getting all the multiple choice questions from the database relating to this flow but using the retrieve method.
        List<MultipleChoiceQuestion> multipleChoiceQuestions = retrieveMultipleChoiceQuestions(flowId);

        // next, lets creat a map to store the statistics, the map has a key thats a string and the value is another map
        Map<String, Map<String, Integer>> statistics = new HashMap<>();// the big outer container map

        // iterating over mc questions
        for (MultipleChoiceQuestion question : multipleChoiceQuestions) {
            // i need to access the question content for the string key
            String questionContent = question.getQuestionContent();

            // lets declare the inner map here.
            Map<String, Integer> answerCountMap; // key is the answer value and the value of the map is  the count of the answer, how many time it has been answered basically
            if (statistics.containsKey(questionContent)) {
                //  i need to check IF the question content is already in the map as a key.
                answerCountMap = statistics.get(questionContent);// assign that existing inner map to it if exist
            } else {
                // if it dont exist, im going to create a map for it in the statistics map, im going to use the question content ans key, and the value is a new map
                answerCountMap = new HashMap<>(); // just an empty map
                statistics.put(questionContent, answerCountMap); // adding the new map to the statistics map. new map is the inner map and the outer map is the bigger container the whole statistic map
            }


            // iterating over  each answer for this question, we are still in the outer loop, looping aaging over the mc questions
            for (MultipleChoiceAnswer answer : question.getAnswers()) { // a mc question has a list of choices as answer


                // iterating over the selected choices in the answer
                for (Choice choice : answer.getSelectedChoices()) {


                    // getting the textual value of the choice
                    String choiceValue = choice.getValue();

                    // checking if the choice is already in the inner map as a  key
                    if (answerCountMap.containsKey(choiceValue)) {


                        // increment the value for that choice by 1
                        answerCountMap.put(choiceValue, answerCountMap.get(choiceValue) + 1);


                    } else {
                        // other siwse, if the choice is not in the inner map, i will add it to the inner map with a value of 1
                        answerCountMap.put(choiceValue, 1);
                    }
                }
            }
        }

        return statistics;
    }


    public void addMultipleChoiceQuestionsToTheTextFileToDownloadedInOsDownload(Long flowId) {
        Map<String, Map<String, Integer>> statistics = getMultipleChoiceQuestionStatistics(flowId);
        for (Map.Entry<String, Map<String, Integer>> entry : statistics.entrySet()) {
            String questionContent = entry.getKey();
            theTextFileToDownloadedInOsDownload.append("multiple choice question: ").append(questionContent).append("\n");
            Map<String, Integer> answerCountMap = entry.getValue();
            for (Map.Entry<String, Integer> answerEntry : answerCountMap.entrySet()) {
                String answer = answerEntry.getKey();
                Integer count = answerEntry.getValue();
                theTextFileToDownloadedInOsDownload.append(answer).append(": ").append(count).append(" times answered. ").append("\n");
            }
            theTextFileToDownloadedInOsDownload.append("\n");
        }
    }


    public Map<String, ArrayList<String>> anOpenQuestionWithAllOfItsAnswers(Long flowId) {
        List<OpenQuestion> openQuestions = retrieveOpenQuestions(flowId);
        Map<String, ArrayList<String>> answers = new HashMap<>();
        for (OpenQuestion question : openQuestions) {
            String questionContent = question.getQuestionContent();
            ArrayList<String> answerList = new ArrayList<>();
            for (OpenAnswer answer : question.getAnswers()) {
                answerList.add(answer.getTextAnswer());
            }
            answers.put(questionContent, answerList);
        }
        return answers;
    }


    public void addOpenQuestionsToTheTextFileToDownloadedInOsDownload(Long flowId) {
        Map<String, ArrayList<String>> answers = anOpenQuestionWithAllOfItsAnswers(flowId);
        for (Map.Entry<String, ArrayList<String>> entry : answers.entrySet()) {
            String questionContent = entry.getKey();
            theTextFileToDownloadedInOsDownload.append("open question").append(questionContent).append("\n");
            ArrayList<String> answerList = entry.getValue();
            for (String answer : answerList) {
                if (answer == null) {
                    continue;
                }
                theTextFileToDownloadedInOsDownload.append(answer).append("\n");
            }
            theTextFileToDownloadedInOsDownload.append("\n");
        }
    }


    public Map<String, Map<String, Integer>> getYesNoQuestionsStatistics(Long flowId) {

        List<YesNoQuestion> yesNoQuestions = retrieveYesNoQuestions(flowId);
        Map<String, Map<String, Integer>> statistics = new HashMap<>();
        for (YesNoQuestion question : yesNoQuestions) {

            List<YesNoAnswer> answers = question.getAnswers();
            String questionContent = question.getQuestionContent();

            Map<String, Integer> answerCountMap = new HashMap<>();
            answerCountMap.put("YES", 0);
            answerCountMap.put("NO", 0);
            answerCountMap.put("SKIPPED", 0);


            for (YesNoAnswer answer : answers) {
                if (answer.getSelectedChoice() == null) {
                    answerCountMap.put("SKIPPED", answerCountMap.get("SKIPPED") + 1);
                } else if (answer.getSelectedChoice()) {
                    answerCountMap.put("YES", answerCountMap.get("YES") + 1);
                } else {
                    answerCountMap.put("NO", answerCountMap.get("NO") + 1);
                }
            }
            statistics.put(questionContent, answerCountMap);
        }

        return statistics;
    }


    public void addYesNoQuestionsToTheTextFileToDownloadedInOsDownload(Long flowId) {
        Map<String, Map<String, Integer>> statistics = getYesNoQuestionsStatistics(flowId);
        for (Map.Entry<String, Map<String, Integer>> entry : statistics.entrySet()) {
            String questionContent = entry.getKey();
            theTextFileToDownloadedInOsDownload.append("yes no question: ").append(questionContent).append("\n");
            Map<String, Integer> answerCountMap = entry.getValue();
            for (Map.Entry<String, Integer> answerEntry : answerCountMap.entrySet()) {
                String answer = answerEntry.getKey();
                Integer count = answerEntry.getValue();
                theTextFileToDownloadedInOsDownload.append(answer).append(": ").append(count).append(" times answered. ").append("\n");
            }
            theTextFileToDownloadedInOsDownload.append("\n");
        }
    }


    public Map<String, Map<Integer, Integer>> getScaleQuestionStatistics(Long flowId) {
        List<ScaleQuestion> scaleQuestions = retrieveScaleQuestions(flowId);
        Map<String, Map<Integer, Integer>> statistics = new HashMap<>();
        for (ScaleQuestion question : scaleQuestions) {
            String questionContent = question.getQuestionContent();
            Map<Integer, Integer> answerCountMap = new HashMap<>();
            for (ScaleAnswer answer : question.getAnswers()) {
                Integer scaleValue = answer.getAnswerValue();
                if (answerCountMap.containsKey(scaleValue)) {
                    answerCountMap.put(scaleValue, answerCountMap.get(scaleValue) + 1);
                } else {
                    answerCountMap.put(scaleValue, 1);
                }
            }
            statistics.put(questionContent, answerCountMap);
        }
        return statistics;
    }


    public void addScaleQuestionsToTheTextFileToDownloadedInOsDownload(Long flowId) {
        Map<String, Map<Integer, Integer>> statistics = getScaleQuestionStatistics(flowId);
        for (Map.Entry<String, Map<Integer, Integer>> entry : statistics.entrySet()) {
            String questionContent = entry.getKey();
            theTextFileToDownloadedInOsDownload.append("scale question: ").append(questionContent).append("\n");
            Map<Integer, Integer> answerCountMap = entry.getValue();
            for (Map.Entry<Integer, Integer> answerEntry : answerCountMap.entrySet()) {
                Integer answer = answerEntry.getKey();
                Integer count = answerEntry.getValue();
                theTextFileToDownloadedInOsDownload.append(answer).append(": ").append(count).append(" times answered. ").append("\n");
            }
            theTextFileToDownloadedInOsDownload.append("\n");
        }
    }


    public Map<String, Map<String, Integer>> getSingleChoiceQuestions(Long flowId) {

        List<SingleChoiceQuestion> singleChoiceQuestions = retrieveSingleChoiceQuestions(flowId);

        Map<String, Map<String, Integer>> statistics = new HashMap<>();

        for (SingleChoiceQuestion question : singleChoiceQuestions) {

            String questionContent = question.getQuestionContent();

            Map<String, Integer> answerCountMap = new HashMap<>();

            for (SingleChoiceAnswer answer : question.getAnswers()) {

                Choice selectedChoice = answer.getSelectedChoice();

                if (selectedChoice != null) {
                    String choiceValue = selectedChoice.getValue();

                    if (choiceValue != null) {
                        if (answerCountMap.containsKey(choiceValue)) {
                            answerCountMap.put(choiceValue, answerCountMap.get(choiceValue) + 1);
                        } else {
                            answerCountMap.put(choiceValue, 1);
                        }
                    }
                }
            }
            statistics.put(questionContent, answerCountMap);
        }
        return statistics;
    }


    public void addSingleChoiceQuestionsToTheTextFileToDownloadedInOsDownload(Long flowId) {

        Map<String, Map<String, Integer>> statistics = getSingleChoiceQuestions(flowId);

        for (Map.Entry<String, Map<String, Integer>> entry : statistics.entrySet()) {

            String questionContent = entry.getKey();
            theTextFileToDownloadedInOsDownload.append("single choice question: ").append(questionContent).append("\n");

            Map<String, Integer> answerCountMap = entry.getValue();

            for (Map.Entry<String, Integer> answerEntry : answerCountMap.entrySet()) {

                String answer = answerEntry.getKey();
                Integer count = answerEntry.getValue();
                theTextFileToDownloadedInOsDownload.append(answer).append(": ").append(count).append(" times answered. ").append("\n");
            }
            theTextFileToDownloadedInOsDownload.append("\n");
        }
    }


    @Transactional
    @Override
    @Async
    public void export(Long flowId) {

        final Flow flow = flowRepository.findById(flowId).orElseThrow(() -> new RuntimeException("Flow not found"));
        final String fileName = flow.getName() + ".txt";
        String userHome = System.getProperty("user.home");
        Path downloadsPath = Paths.get(userHome, "Downloads", fileName);

        addMultipleChoiceQuestionsToTheTextFileToDownloadedInOsDownload(flowId);
        addOpenQuestionsToTheTextFileToDownloadedInOsDownload(flowId);
        addYesNoQuestionsToTheTextFileToDownloadedInOsDownload(flowId);
        addScaleQuestionsToTheTextFileToDownloadedInOsDownload(flowId);
        addSingleChoiceQuestionsToTheTextFileToDownloadedInOsDownload(flowId);

        try (BufferedWriter writer = Files.newBufferedWriter(downloadsPath)) {
            writer.write(theTextFileToDownloadedInOsDownload.toString());
        } catch (IOException e) {
            logger.error("Error writing to file", e);
        }

        theTextFileToDownloadedInOsDownload = new StringBuilder();
    }
}