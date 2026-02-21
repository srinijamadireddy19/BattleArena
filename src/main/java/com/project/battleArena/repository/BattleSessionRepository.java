package com.project.battleArena.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.project.battleArena.entity.BattleSessions;

public interface BattleSessionRepository extends JpaRepository<BattleSessions, Long> {
    
}
