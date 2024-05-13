package be.kdg.votify.persistance;

import be.kdg.votify.domain.project.Notes;
import org.springframework.data.jpa.repository.JpaRepository;

public interface NotesRepository extends JpaRepository<Notes,Long> {
}
