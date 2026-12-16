package com.spaceee39.tennis_scoreboard.model;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name="matches")
@Setter
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Match {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    @Column(name = "player1Id", nullable = false)
    private Long player1Id;

    @Column(name = "player2Id", nullable = false)
    private Long player2Id;

    @Column(name = "winnerId", nullable = false)
    private Long winnerId;

    public Match(Long player1Id, Long player2Id, Long winnerId) {
        this.player1Id = player1Id;
        this.player2Id = player2Id;
        this.winnerId = winnerId;
    }
}
