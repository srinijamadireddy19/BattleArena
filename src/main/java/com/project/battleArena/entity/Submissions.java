package com.project.battleArena.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Index;
import jakarta.persistence.Table;
import jakarta.persistence.Column;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.UniqueConstraint;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;
import java.util.Date;

@Entity
@Table(
    name = "submissions",
    uniqueConstraints = @UniqueConstraint(
        columnNames = {"candidate_id", "battle_session_id"}
    ),
    indexes = {
        @Index(name = "idx_submission_battle", columnList = "battle_session_id"),
        @Index(name = "idx_submission_score", columnList = "score")
    }
)
public class Submissions {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "candidate_id", nullable = false)
    @OnDelete(action = OnDeleteAction.CASCADE)
    private Users candidate;

    @ManyToOne
    @JoinColumn(name = "battle_session_id", nullable = false)
    @OnDelete(action = OnDeleteAction.CASCADE)
    private BattleSessions battleSession;

    @Column(nullable = false)
    private Integer score;

    @CreationTimestamp
    @Column(updatable = false)
    private Date submittedAt;

    @Column(nullable = false)
    private Boolean flagged = false;
}
