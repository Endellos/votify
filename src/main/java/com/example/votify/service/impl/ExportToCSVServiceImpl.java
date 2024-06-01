package com.example.votify.service.impl;

import com.example.votify.domain.answer.*;
import com.example.votify.domain.project.Flow;
import com.example.votify.domain.question.*;
import com.example.votify.persistance.FlowRepository;
import com.example.votify.service.contracts.*;
import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVPrinter;
import org.slf4j.Logger;
import org.springframework.stereotype.Service;

import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.util.List;

@Service
public class ExportToCSVServiceImpl implements ExportService {

    private final FlowRepository flowRepository;
    private final MultipleChoiceQuestionService multipleChoiceQuestionService;
    private final Logger logger = org.slf4j.LoggerFactory.getLogger(ExportToCSVServiceImpl.class);
    private final OpenQuestionService openQuestionService;
    private final ScaleQuestionService scaleQuestionService;
    private final SingleChoiceQuestionService singleChoiceQuestionService;
    private final YesNoQuestionService yesNoQuestionService;
    private final AnswerService answerService;

    public ExportToCSVServiceImpl(FlowRepository flowRepository,
                                  MultipleChoiceQuestionService multipleChoiceQuestionService,
                                  OpenQuestionService openQuestionService,
                                  ScaleQuestionService scaleQuestionService,
                                  SingleChoiceQuestionService singleChoiceQuestionService,
                                  YesNoQuestionService yesNoQuestionService,
                                  AnswerService answerService) {
        this.flowRepository = flowRepository;
        this.multipleChoiceQuestionService = multipleChoiceQuestionService;
        this.openQuestionService = openQuestionService;
        this.scaleQuestionService = scaleQuestionService;
        this.singleChoiceQuestionService = singleChoiceQuestionService;
        this.yesNoQuestionService = yesNoQuestionService;
        this.answerService = answerService;
    }


    // retrieving the  multiple choice questions based on the flow id
    @Override
    public List<MultipleChoiceQuestion> retrieveMultipleChoiceQuestions(Long flowId) {
        return multipleChoiceQuestionService.findAllByFlowId(flowId);
    }

    // retrieving the single choice questions based on the flow id
    @Override
    public List<SingleChoiceQuestion> retrieveSingleChoiceQuestions(Long flowId) {
        return null;
    }

    // retrieving the open questions based on the flow id
    @Override
    public List<OpenQuestion> retrieveOpenQuestions(Long flowId) {
        return openQuestionService.findAllByFlowId(flowId);
    }

    // retrieving the scale questions based on the flow id
    @Override
    public List<ScaleQuestion> retrieveScaleQuestions(Long flowId) {
        return scaleQuestionService.findAllByFlowId(flowId);
    }

    // retrieving the yes no questions based on the flow id
    @Override
    public List<YesNoQuestion> retrieveYesNoQuestions(Long flowId) {
        return yesNoQuestionService.findAllByFlowId(flowId);
    }


    // from here the processing of each exported group of questions and theio answers will be started

    // exporting and appending the multiple choice questions and their answers to the csv file
    @Override
    public void processMultipleChoiceQuestionsAndExportAsCsv(List<MultipleChoiceQuestion> multipleChoiceQuestions,
                                                             String fileName) {
        try (
                BufferedWriter writer = Files.newBufferedWriter(Paths.get(fileName), StandardOpenOption.CREATE, StandardOpenOption.APPEND);
                CSVPrinter csvPrinter = new CSVPrinter(writer, CSVFormat.DEFAULT);
        ) {
            // Check if the file is empty and write the header if necessary
            if (Files.size(Paths.get(fileName)) == 0) {
                csvPrinter.printRecord("Type", "Question", "Answer");
            }

            for (MultipleChoiceQuestion multipleChoiceQuestion : multipleChoiceQuestions) {
                String questionType = multipleChoiceQuestion.getClass().getSimpleName();
                List<MultipleChoiceAnswer> answers = multipleChoiceQuestion.getAnswers();
                for (MultipleChoiceAnswer answer : answers) {
                    for (Choice choice : answer.getSelectedChoices()) {
                        csvPrinter.printRecord(questionType, multipleChoiceQuestion.getQuestionContent(), choice.getValue());
                    }
                }
            }
            csvPrinter.flush();
        } catch (IOException e) {
            logger.error("Error while exporting multiple choice questions", e);
        }
    }



    // exporting and appending the open questions and their answers to the csv file
    void processOpenQuestionsAndExportAsCsv(List<OpenQuestion> openQuestions, String fileName) {

        try (
                BufferedWriter writer = Files.newBufferedWriter(Paths.get(fileName), StandardOpenOption.CREATE, StandardOpenOption.APPEND);
                CSVPrinter csvPrinter = new CSVPrinter(writer, CSVFormat.DEFAULT);
        ) {
            // Check if the file is empty and write the header if necessary
            if (Files.size(Paths.get(fileName)) == 0) {
                csvPrinter.printRecord("Type", "Question", "Answer");
            }

            for (OpenQuestion openQuestion : openQuestions) {
                String questionType = openQuestion.getClass().getSimpleName(); // Get the type of the question
                List<OpenAnswer> answers = openQuestion.getAnswers();
                for (OpenAnswer answer : answers) {
                    csvPrinter.printRecord(questionType, openQuestion.getQuestionContent(), answer.getTextAnswer());
                }
            }
            csvPrinter.flush();
        } catch (IOException e) {
            logger.error("Error while exporting open questions", e);
        }
    }


    // exporting and appending the scale questions and their answers to the csv file
    private void processScaleQuestionsAndExportAsCsv(List<ScaleQuestion> scaleQuestions, String fileName) {
        try (
                BufferedWriter writer = Files.newBufferedWriter(Paths.get(fileName), StandardOpenOption.CREATE, StandardOpenOption.APPEND);
                CSVPrinter csvPrinter = new CSVPrinter(writer, CSVFormat.DEFAULT);
        ) {
            // Check if the file is empty and write the header if necessary
            if (Files.size(Paths.get(fileName)) == 0) {
                csvPrinter.printRecord("Type", "Question", "Answer");
            }

            for (ScaleQuestion scaleQuestion : scaleQuestions) {
                String questionType = scaleQuestion.getClass().getSimpleName();
                List<ScaleAnswer> answers = scaleQuestion.getAnswers();
                for (ScaleAnswer answer : answers) {
                    csvPrinter.printRecord(questionType, scaleQuestion.getQuestionContent(), answer.getAnswerValue());
                }
            }
            csvPrinter.flush();
        } catch (IOException e) {
            logger.error("Error while exporting scale questions", e);
        }

    }

// exporting the flow based on the flow id
    @Override
    public void export(Long flowId) {

        final Flow flow = flowRepository.findById(flowId).orElseThrow(() -> new RuntimeException("Flow not found"));
        final String fileName = flow.getName() + ".csv";


        List<MultipleChoiceQuestion> multipleChoiceQuestions = retrieveMultipleChoiceQuestions(flowId);
        processMultipleChoiceQuestionsAndExportAsCsv(multipleChoiceQuestions, fileName);


        List<OpenQuestion> openQuestions = retrieveOpenQuestions(flowId);
        processOpenQuestionsAndExportAsCsv(openQuestions, fileName);

        List<ScaleQuestion> scaleQuestions = retrieveScaleQuestions(flowId);
        processScaleQuestionsAndExportAsCsv(scaleQuestions, fileName);


    }

}