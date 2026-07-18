package com.betting.entity;


import jakarta.persistence.*;
import lombok.*;


@Entity
@Table(
        name = "player_statistics",
        indexes = {

                @Index(
                        name = "idx_statistics_player",
                        columnList = "player_id"
                )

        }
)
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PlayerStatistics {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(
            name = "player_id",
            nullable = false
    )
    private Player player;


    private Integer matchesPlayed;


    private Integer wins;


    private Integer losses;


    private Integer aces;


    private Double firstServePercentage;


    private Integer breakPointsSaved;

}