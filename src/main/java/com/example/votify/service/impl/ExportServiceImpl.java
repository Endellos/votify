package com.example.votify.service.impl;
import com.example.votify.domain.answer.*;
import com.example.votify.domain.project.Flow;
import com.example.votify.domain.question.*;
import com.example.votify.persistance.FlowRepository;
import com.example.votify.service.contracts.*;
import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVPrinter;
import org.springframework.stereotype.Service;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.List;

@Service
public class ExportServiceImpl implements ExportService {

    private final FlowRepository flowRepository;
    private final MultipleChoiceQuestionService multipleChoiceQuestionService;
    private final OpenQuestionService openQuestionService;
    private final ScaleQuestionService scaleQuestionService;
    private final SingleChoiceQuestionService singleChoiceQuestionService;
    private final YesNoQuestionService yesNoQuestionService;
    private final AnswerService answerService;

    public ExportServiceImpl(FlowRepository flowRepository,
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
    public void export(Long flowId) {

        Flow flow = flowRepository.findById(flowId).orElseThrow(() -> new RuntimeException("Flow not found"));
        List<MultipleChoiceQuestion> multipleChoiceQuestions = multipleChoiceQuestionService.findAllByFlowId(flowId);
        List<OpenQuestion> openQuestions = openQuestionService.findAllByFlowId(flowId);
        List<ScaleQuestion> scaleQuestions = scaleQuestionService.findAllByFlowId(flowId);
//        List<SingleChoiceQuestion> singleChoiceQuestions = singleChoiceQuestionService.findByFlowId(flowId);
//        List<YesNoQuestion> yesNoQuestions = yesNoQuestionService.findAllByFlowId(flowId);

        String flowBeingExported = flow.getName();
        String fileName = "flow_" + flowBeingExported + ".csv";

        try (BufferedWriter writer = Files.newBufferedWriter(Paths.get(fileName));
             CSVPrinter csvPrinter = new CSVPrinter(writer, CSVFormat.DEFAULT.withHeader("Question ID", "Question Type", "Question Text", "Answer"))) {

//            if (multipleChoiceQuestions != null && !multipleChoiceQuestions.isEmpty()) {
//                processQuestions(multipleChoiceQuestions, "MultipleChoice", csvPrinter);
//            }
            if (openQuestions != null && !openQuestions.isEmpty()) {
                processQuestions(openQuestions, "Open", csvPrinter);
            }
            if (scaleQuestions != null && !scaleQuestions.isEmpty()) {
                processQuestions(scaleQuestions, "Scale", csvPrinter);
            }
//            if (singleChoiceQuestions != null && !singleChoiceQuestions.isEmpty()) {
//                processQuestions(singleChoiceQuestions, "SingleChoice", csvPrinter);
//            }
//            if (yesNoQuestions != null && !yesNoQuestions.isEmpty()) {
//                processQuestions(yesNoQuestions, "YesNo", csvPrinter);
//            }

            csvPrinter.flush();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private <T extends Question> void processQuestions(List<T> questions, String questionType, CSVPrinter csvPrinter) throws IOException {
        for (T question : questions) {
            List<Answer> answers = answerService.findAnswersByQuestionId(question.getId());
            for (Answer answer : answers) {
                if (answer != null && answer instanceof MultipleChoiceAnswer multipleChoiceAnswer) {
                    String selectedChoices = multipleChoiceAnswer.getSelectedChoices().stream()
                            .map(Choice::getValue)
                            .reduce((a, b) -> a + ", " + b)
                            .orElse("No selection");
                    csvPrinter.printRecord(question.getId(), questionType, question.getQuestionContent(), selectedChoices);
                } else if (answer instanceof OpenAnswer) {
                    OpenAnswer openAnswer = (OpenAnswer) answer;
                    csvPrinter.printRecord(question.getId(), questionType, question.getQuestionContent(), openAnswer.getTextAnswer());
                } else if (answer instanceof ScaleAnswer) {
                    ScaleAnswer scaleAnswer = (ScaleAnswer) answer;
                    csvPrinter.printRecord(question.getId(), questionType, question.getQuestionContent(), scaleAnswer.getAnswerValue());
                } else if (answer instanceof SingleChoiceAnswer) {
                    SingleChoiceAnswer singleChoiceAnswer = (SingleChoiceAnswer) answer;
                    csvPrinter.printRecord(question.getId(), questionType, question.getQuestionContent(), singleChoiceAnswer.getSelectedChoice().getValue());
                } else if (answer instanceof YesNoAnswer) {
                    YesNoAnswer yesNoAnswer = (YesNoAnswer) answer;
                    csvPrinter.printRecord(question.getId(), questionType, question.getQuestionContent(), yesNoAnswer.isSelectedChoice() ? "Yes" : "No");
                } else {
                    csvPrinter.printRecord(question.getId(), questionType, question.getQuestionContent(), "Answer type not supported");
                }
            }
        }
    }
}