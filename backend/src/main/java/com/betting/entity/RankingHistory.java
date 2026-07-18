package com.betting.entity;


import jakarta.persistence.*;
import lombok.*;


import java.time.LocalDate;


@Entity
@Table(
        name = "ranking_history",
        indexes = {

                @Index(
                        name = "idx_ranking_player",
                        columnList = "player_id"
                )

        }
)
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RankingHistory {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;



    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(
            name = "player_id",
            nullable = false
    )
    private Player player;



    private Integer ranking;



    private LocalDate date;

}