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

    @ManyToOne
    @Column(name = "player1", nullable = false)
    private Player firstPlayer;

    @ManyToOne
    @Column(name = "player2", nullable = false)
    private Player secondPlayer;

    @ManyToOne
    @Column(name = "winner", nullable = false)
    private Player winnerPlayer;

    public Match(Player firstPlayer, Player secondPlayer, Player winnerPlayer) {
        this.firstPlayer = firstPlayer;
        this.secondPlayer = secondPlayer;
        this.winnerPlayer = winnerPlayer;
    }
}
