package com.example.votify.persistance;

import com.example.votify.domain.project.Notes;
import org.springframework.data.jpa.repository.JpaRepository;

public interface NotesRepository extends JpaRepository<Notes,Long> {
}
