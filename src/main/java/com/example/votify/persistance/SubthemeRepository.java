package com.example.votify.persistance;

import com.example.votify.domain.project.Subtheme;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SubthemeRepository extends JpaRepository<Subtheme, Integer> {
    Subtheme getByName(String subtheme);
}
