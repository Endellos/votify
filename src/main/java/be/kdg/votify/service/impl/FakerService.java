package be.kdg.votify.service.impl;

import be.kdg.votify.domain.project.EducationLevel;
import be.kdg.votify.domain.project.MaritalStatus;
import be.kdg.votify.domain.project.Notes;
import be.kdg.votify.domain.session.Installation;
import be.kdg.votify.domain.session.InteractionSession;
import be.kdg.votify.persistance.InteractionSessionRepository;
import be.kdg.votify.persistance.NotesRepository;
import net.datafaker.Faker;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.Random;

@Service
public class FakerService implements ApplicationRunner {
    private final Faker dataFaker;
    private final InteractionSessionRepository sessionRepository;
    private final NotesRepository notesRepository;

    @Autowired
    public FakerService(Faker dataFaker,
                        InteractionSessionRepository sessionRepository, NotesRepository notesRepository) {
        this.dataFaker = dataFaker;
        this.sessionRepository = sessionRepository;
        this.notesRepository = notesRepository;
    }

    @Override
    public void run(ApplicationArguments args) {
        generateAndSaveDummyData(1000);
    }
    private void generateAndSaveDummyData(int count) {
        for (int i = 0; i < count; i++) {
            // Generate a note
            Notes note = generateNote();
            notesRepository.save(note);

            // Generate an interaction session with the generated note and installation
            InteractionSession session = generateInteractionSession(note);

            // Save the interaction session
            sessionRepository.save(session);
        }
    }

    private Notes generateNote() {
        Notes note = new Notes();
        note.setEducationLevel(getRandomEnumValue(EducationLevel.class));
        note.setMaritalStatus(getRandomEnumValue(MaritalStatus.class));
        note.setAge(dataFaker.number().numberBetween(18, 25));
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

        // Set the generated note
        session.setNotes(note);

        // Generate a random installation ID between 1 and 50
        int installationId = dataFaker.number().numberBetween(1,50);
        Installation installation = new Installation();
        installation.setId((long) installationId);
        session.setInstallation(installation);

        return session;
    }

    private LocalDateTime generateRandomStartTime() {
        int randomDays = dataFaker.number().numberBetween(1,29); // Generate random number of days between 0 and 29
        return LocalDateTime.now().minusDays(randomDays);
    }

    private Duration generateRandomDuration() {
        long minutes = dataFaker.number().numberBetween(1,60);
        return Duration.ofMinutes(minutes);
    }


    private <T extends Enum<?>> T getRandomEnumValue(Class<T> clazz) {
        Random random = new Random();
        T[] enumValues = clazz.getEnumConstants();
        return enumValues[random.nextInt(enumValues.length)];
    }
}
