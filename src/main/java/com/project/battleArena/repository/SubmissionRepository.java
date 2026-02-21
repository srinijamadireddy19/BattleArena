package com.project.battleArena.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.project.battleArena.entity.Submissions;
import java.util.List;

public interface SubmissionRepository extends JpaRepository<Submissions, Long> {
    
    boolean existsByCandidateIdAndBattleSessionId(Long candidateId, Long battleSessionId);

    List<Submissions> findByBattleSessionIdOrderByScoreDesc(Long battleSessionId);

}
