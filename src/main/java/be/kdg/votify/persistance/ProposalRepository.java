package be.kdg.votify.persistance;
import be.kdg.votify.domain.idea.Proposal;
import org.springframework.data.jpa.repository.JpaRepository;
public interface ProposalRepository extends JpaRepository<Proposal, Long>{}