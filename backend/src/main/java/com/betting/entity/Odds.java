package com.betting.entity;


import jakarta.persistence.*;
import lombok.*;


import java.time.LocalDateTime;


@Entity
@Table(
        name = "odds",
        indexes = {

                @Index(
                        name = "idx_odds_match",
                        columnList = "match_id"
                )

        }
)
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Odds {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;



    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(
            name = "match_id",
            nullable = false
    )
    private Match match;



    private String bookmaker;



    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(
            name = "player_id",
            nullable = false
    )
    private Player player;



    private Double decimalOdd;


    private LocalDateTime timestamp;

}