package com.project.battleArena.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.project.battleArena.entity.Challenge;

public interface ChallengeRepository extends JpaRepository<Challenge, Long> {
    
}
