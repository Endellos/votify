package be.kdg.votify.persistance;

import be.kdg.votify.domain.project.Statement;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StatementRepository extends JpaRepository<Statement, Long> {
}
