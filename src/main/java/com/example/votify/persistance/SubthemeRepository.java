package com.example.votify.persistance;

import com.example.votify.domain.project.Subtheme;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface SubthemeRepository extends JpaRepository<Subtheme, Integer> {

    @Query("SELECT s FROM Subtheme s WHERE s.project.id = :projectId AND s.name = :subthemeName")
    Subtheme findByProjectIdAndName(int projectId, String subthemeName);
}
