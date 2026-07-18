package com.betting.entity;

import com.betting.BettingApplication;


import jakarta.persistence.*;
import lombok.*;


import java.time.LocalDate;

@Entity
@Table(
        name = "matches",
        indexes = {
                @Index(
                        name = "idx_match_date",
                        columnList = "date"
                )
        }
)
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Match {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(
            name = "player_a_id",
            nullable = false
    )
    private Player playerA;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(
            name = "player_b_id",
            nullable = false
    )
    private Player playerB;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(
            name = "tournament_id",
            nullable = false
    )
    private Tournament tournament;

    private LocalDate date;
    private String score;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(
            name = "winner_id"
    )
    private Player winner;
}