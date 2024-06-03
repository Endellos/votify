package com.example.votify.service.impl;

import com.example.votify.domain.answer.*;
import com.example.votify.domain.project.Flow;
import com.example.votify.domain.question.*;
import com.example.votify.domain.session.*;
import com.example.votify.persistance.*;
import net.datafaker.Faker;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

@Service
@Profile("seeding")
public class FakerService implements ApplicationRunner {
    private final Faker dataFaker;
    private final InteractionSessionRepository sessionRepository;
    private final NotesRepository notesRepository;
    private final FlowRepository flowRepository;
    private final QuestionRepository questionRepository;
    private final AnswerRepository answerRepository;

    @Autowired
    public FakerService(Faker dataFaker,
                        InteractionSessionRepository sessionRepository, NotesRepository notesRepository, FlowRepository flowRepository,
                        QuestionRepository questionRepository,
                        AnswerRepository answerRepository) {
        this.dataFaker = dataFaker;
        this.sessionRepository = sessionRepository;
        this.notesRepository = notesRepository;
        this.flowRepository = flowRepository;
        this.questionRepository = questionRepository;
        this.answerRepository = answerRepository;
    }

    @Override
    public void run(ApplicationArguments args) {
//        generateAndSaveDummyData(1000);
//        answerQuestions(20);
    }


    @Transactional
    public void answerQuestions(int count) {
        for (int j = 0; j < count; j++) {
            var flows = flowRepository.findAll();
            for (int o = 0; o < flows.size(); o++) {
                var questionList = questionRepository.findByFlow_Id(flows.get(o).getId());


                for (Question question : questionList) {

                    if (question instanceof MultipleChoiceQuestion) {
                        MultipleChoiceAnswer multipleChoiceAnswer = new MultipleChoiceAnswer();
                        boolean isSkipped = dataFaker.random().nextBoolean();
                        multipleChoiceAnswer.setSkipped(isSkipped);
                        if (!isSkipped) {
                            List<Choice> choices = ((MultipleChoiceQuestion) question).getPossibleChoices();
                            int pickedChoices = dataFaker.random().nextInt(1, choices.size());
                            List<Choice> selectedChoices = new ArrayList<>();
                            for (int i = 0; i < pickedChoices; i++) {
                                int choice = dataFaker.random().nextInt(1, choices.size() - 1);
                                selectedChoices.add(choices.get(choice));
                            }
                            multipleChoiceAnswer.setSelectedChoices(selectedChoices);
                        }
                        multipleChoiceAnswer.setQuestion(question);
                        question.addAnswer(multipleChoiceAnswer);
                        answerRepository.save(multipleChoiceAnswer);
                        questionRepository.save(question);



                    } else if (question instanceof OpenQuestion) {
                        OpenAnswer openAnswer = new OpenAnswer();
                        boolean isSkipped = dataFaker.random().nextBoolean();
                        openAnswer.setSkipped(isSkipped);
                        if (!isSkipped) {
                            openAnswer.setTextAnswer(dataFaker.lorem().sentence());
                        }
                        openAnswer.setQuestion(question);
                        question.addAnswer(openAnswer);

                        answerRepository.save(openAnswer);
                        questionRepository.save(question);

                    } else if (question instanceof ScaleQuestion) {
                        ScaleAnswer scaleAnswer = new ScaleAnswer();
                        boolean isSkipped = dataFaker.random().nextBoolean();
                        scaleAnswer.setSkipped(isSkipped);
                        if (!isSkipped) {
                            int scale = dataFaker.random().nextInt(1, 6);
                            scaleAnswer.setAnswerValue(scale);
                        }
                        scaleAnswer.setQuestion(question);
                        question.addAnswer(scaleAnswer);

                        answerRepository.save(scaleAnswer);
                        questionRepository.save(question);

                    } else if (question instanceof SingleChoiceQuestion) {
                        SingleChoiceAnswer singleChoiceAnswer = new SingleChoiceAnswer();
                        boolean isSkipped = dataFaker.random().nextBoolean();
                        singleChoiceAnswer.setSkipped(isSkipped);
                        if (!isSkipped) {
                            List<Choice> choices = ((SingleChoiceQuestion) question).getPossibleChoices();
                            int randomChoice = dataFaker.random().nextInt(1, choices.size() - 1);
                            singleChoiceAnswer.setSelectedChoice(choices.get(randomChoice));
                        }
                        singleChoiceAnswer.setQuestion(question);
                        question.addAnswer(singleChoiceAnswer);

                        answerRepository.save(singleChoiceAnswer);
                        questionRepository.save(question);

                    } else if (question instanceof YesNoQuestion) {
                        YesNoAnswer yesNoAnswer = new YesNoAnswer();
                        boolean isSkipped = dataFaker.random().nextBoolean();
                        yesNoAnswer.setSkipped(isSkipped);
                        if (!isSkipped) {
                            boolean selectedChoice = dataFaker.random().nextBoolean();
                            yesNoAnswer.setSelectedChoice(selectedChoice);
                        }
                        yesNoAnswer.setQuestion(question);
                        question.addAnswer(yesNoAnswer);

                        answerRepository.save(yesNoAnswer);
                        questionRepository.save(question);
                    }

                }
            }
        }

    }


    private void generateAndSaveDummyData(int count) {
        for (int i = 0; i < count; i++) {
            Notes note = generateNote();
            notesRepository.save(note);

            InteractionSession session = generateInteractionSession(note);
            List<Flow> flows = flowRepository.findAll();
            if (!flows.isEmpty()) {
                int randomIndex = dataFaker.number().numberBetween(0, flows.size());
                Flow randomFlow = flows.get(randomIndex);
                session.addFlow(randomFlow);
            }
            sessionRepository.save(session);
        }
    }


    private Notes generateNote() {
        Notes note = new Notes();
        note.setEducationLevel(getRandomEnumValue(EducationLevel.class));
        note.setMaritalStatus(getRandomEnumValue(MaritalStatus.class));
        note.setAge(dataFaker.number().numberBetween(15, 65));
        note.setText(dataFaker.lorem().sentence());
        return note;
    }

    private InteractionSession generateInteractionSession(Notes note) {
        InteractionSession session = new InteractionSession();
        LocalDateTime startTime = generateRandomStartTime();
        Duration duration = generateRandomDuration();
        LocalDateTime endTime = startTime.plus(duration);
        session.setStartTime(startTime);
        session.setEndTime(endTime);

        session.setNotes(note);

        int installationId = dataFaker.number().numberBetween(1, 4);
        Installation installation = new Installation();
        installation.setId((long) installationId);
        session.setInstallation(installation);

        return session;
    }

    private LocalDateTime generateRandomStartTime() {
        int randomDays = dataFaker.number().numberBetween(1, 29); // Generate random number of days between 0 and 29
        return LocalDateTime.now().minusDays(randomDays);
    }

    private Duration generateRandomDuration() {
        long minutes = dataFaker.number().numberBetween(1, 60);
        return Duration.ofMinutes(minutes);
    }


    private <T extends Enum<?>> T getRandomEnumValue(Class<T> clazz) {
        Random random = new Random();
        T[] enumValues = clazz.getEnumConstants();
        return enumValues[random.nextInt(enumValues.length)];
    }
}
