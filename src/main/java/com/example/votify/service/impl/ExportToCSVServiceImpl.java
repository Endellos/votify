package com.example.votify.service.impl;
import com.example.votify.domain.answer.*;
import com.example.votify.domain.project.Flow;
import com.example.votify.domain.question.*;
import com.example.votify.persistance.FlowRepository;
import com.example.votify.service.contracts.*;
import jakarta.transaction.Transactional;
import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVPrinter;
import org.slf4j.Logger;
import org.springframework.scheduling.annotation.Async;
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



    @Override
    public void processMultipleChoiceQuestionsAndExportAsCsv(List<MultipleChoiceQuestion> multipleChoiceQuestions,
                                                             String fileName) {
        try (
                BufferedWriter writer = Files.newBufferedWriter(Paths.get(fileName), StandardOpenOption.CREATE, StandardOpenOption.APPEND);
                CSVPrinter csvPrinter = new CSVPrinter(writer, CSVFormat.DEFAULT);
        ) {
            if (Files.size(Paths.get(fileName)) == 0) {
                csvPrinter.printRecord("Type", "Question", "Answer");
            }

            for (MultipleChoiceQuestion multipleChoiceQuestion : multipleChoiceQuestions) {
                String questionType = multipleChoiceQuestion.getClass().getSimpleName();
                List<MultipleChoiceAnswer> answers = multipleChoiceQuestion.getAnswers();
                for (MultipleChoiceAnswer answer : answers) {
                    for (Choice choice : answer.getSelectedChoices()) {
                        if (choice.getValue() != null){
                            csvPrinter.printRecord(questionType, multipleChoiceQuestion.getQuestionContent(), choice.getValue());
                        }else {
                            csvPrinter.printRecord(questionType, multipleChoiceQuestion.getQuestionContent(), "SKIPPED");
                        }
                    }
                }
            }
            csvPrinter.flush();
        } catch (IOException e) {
            logger.error("Error while exporting multiple choice questions", e);
        }
    }



    void processOpenQuestionsAndExportAsCsv(List<OpenQuestion> openQuestions, String fileName) {

        try (
                BufferedWriter writer = Files.newBufferedWriter(Paths.get(fileName), StandardOpenOption.CREATE, StandardOpenOption.APPEND);
                CSVPrinter csvPrinter = new CSVPrinter(writer, CSVFormat.DEFAULT);
        ) {
            if (Files.size(Paths.get(fileName)) == 0) {
                csvPrinter.printRecord("Type", "Question", "Answer");
            }

            for (OpenQuestion openQuestion : openQuestions) {
                String questionType = openQuestion.getClass().getSimpleName();
                List<OpenAnswer> answers = openQuestion.getAnswers();
                for (OpenAnswer answer : answers) {
                    if (answer.getTextAnswer() != null){
                        csvPrinter.printRecord(questionType, openQuestion.getQuestionContent(), answer.getTextAnswer());
                    }
                    else {
                        csvPrinter.printRecord(questionType, openQuestion.getQuestionContent(), "SKIPPED");
                    }
                }
            }
            csvPrinter.flush();
        } catch (IOException e) {
            logger.error("Error while exporting open questions", e);
        }
    }



    private void processScaleQuestionsAndExportAsCsv(List<ScaleQuestion> scaleQuestions, String fileName) {
        try (
                BufferedWriter writer = Files.newBufferedWriter(Paths.get(fileName), StandardOpenOption.CREATE, StandardOpenOption.APPEND);
                CSVPrinter csvPrinter = new CSVPrinter(writer, CSVFormat.DEFAULT);
        ) {
            if (Files.size(Paths.get(fileName)) == 0) {
                csvPrinter.printRecord("Type", "Question", "Answer");
            }

            for (ScaleQuestion scaleQuestion : scaleQuestions) {
                String questionType = scaleQuestion.getClass().getSimpleName();
                List<ScaleAnswer> answers = scaleQuestion.getAnswers();
                for (ScaleAnswer answer : answers) {
                    if (answer.getAnswerValue() != null){
                        csvPrinter.printRecord(questionType, scaleQuestion.getQuestionContent(), answer.getAnswerValue());
                    }
                    else {
                        csvPrinter.printRecord(questionType, scaleQuestion.getQuestionContent(), "SKIPPED");
                    }
                }
            }
            csvPrinter.flush();
        } catch (IOException e) {
            logger.error("Error while exporting scale questions", e);
        }
    }

    private void processSingleChoiceQuestionsAndExportAsCsv(List<SingleChoiceQuestion> singleChoiceQuestions, String fileName) {
        try (
                BufferedWriter writer = Files.newBufferedWriter(Paths.get(fileName), StandardOpenOption.CREATE, StandardOpenOption.APPEND);
                CSVPrinter csvPrinter = new CSVPrinter(writer, CSVFormat.DEFAULT);
        ) {
            if (Files.size(Paths.get(fileName)) == 0) {
                csvPrinter.printRecord("Type", "Question", "Answer");
            }

            for (SingleChoiceQuestion singleChoiceQuestion : singleChoiceQuestions) {
                String questionType = singleChoiceQuestion.getClass().getSimpleName();

                List<SingleChoiceAnswer> answers = singleChoiceQuestion.getAnswers();
                for (SingleChoiceAnswer answer : answers) {
                    if (answer.getSelectedChoice().getValue() != null){
                        csvPrinter.printRecord(questionType, singleChoiceQuestion.getQuestionContent(), answer.getSelectedChoice().getValue());
                    }
                    else {
                        csvPrinter.printRecord(questionType, singleChoiceQuestion.getQuestionContent(), "SKIPPED");
                    }
                }
            }
            csvPrinter.flush();
        } catch (IOException e) {
            logger.error("Error while exporting single choice questions", e);
        }
    }




    private void processYesNoQuestionsAndExportAsCsv(List<YesNoQuestion> yesNoQuestions, String fileName) {
        try (
                BufferedWriter writer = Files.newBufferedWriter(Paths.get(fileName), StandardOpenOption.CREATE, StandardOpenOption.APPEND);
                CSVPrinter csvPrinter = new CSVPrinter(writer, CSVFormat.DEFAULT);
        ) {

            if (Files.size(Paths.get(fileName)) == 0) {
                csvPrinter.printRecord("Type", "Question", "Answer");
            }

            for (YesNoQuestion yesNoQuestion : yesNoQuestions) {
                String questionType = yesNoQuestion.getClass().getSimpleName();

                List<YesNoAnswer> answers = yesNoQuestion.getAnswers();
                logger.info("Answers: " + answers);

                for (YesNoAnswer answer : answers) {
                    if (answer.getSelectedChoice() == null){
                        // skipped if selected choice is null
                        csvPrinter.printRecord(questionType, yesNoQuestion.getQuestionContent(), "SKIPPED");
                        continue;
                    }else {
                        csvPrinter.printRecord(questionType, yesNoQuestion.getQuestionContent(), answer.getSelectedChoice());
                    }
                }
            }

            csvPrinter.flush();
        } catch (IOException e) {
            logger.error("Error while exporting yes/no questions", e);
        }
    }


    @Transactional
    @Override
    @Async
    public void export(Long flowId) {

        final Flow flow = flowRepository.findById(flowId).orElseThrow(() -> new RuntimeException("Flow not found"));
        final String fileName = flow.getName() + ".csv";

        List<YesNoQuestion> yesNoQuestions = retrieveYesNoQuestions(flowId);
        processYesNoQuestionsAndExportAsCsv(yesNoQuestions, fileName);

        List<MultipleChoiceQuestion> multipleChoiceQuestions = retrieveMultipleChoiceQuestions(flowId);
        processMultipleChoiceQuestionsAndExportAsCsv(multipleChoiceQuestions, fileName);

        List<OpenQuestion> openQuestions = retrieveOpenQuestions(flowId);
        processOpenQuestionsAndExportAsCsv(openQuestions, fileName);

        List<ScaleQuestion> scaleQuestions = retrieveScaleQuestions(flowId);
        processScaleQuestionsAndExportAsCsv(scaleQuestions, fileName);

        List<SingleChoiceQuestion> singleChoiceQuestions = retrieveSingleChoiceQuestions(flowId);
        processSingleChoiceQuestionsAndExportAsCsv(singleChoiceQuestions, fileName);

    }




}