package com.example.votify.persistance;

import com.example.votify.domain.session.Notes;
import org.springframework.data.jpa.repository.JpaRepository;

public interface NotesRepository extends JpaRepository<Notes, Long> {
}
