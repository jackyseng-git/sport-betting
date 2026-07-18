package com.betting.entity;


import jakarta.persistence.*;
import lombok.*;


import java.util.List;


@Entity
@Table(
        name = "players",
        indexes = {
                @Index(
                        name = "idx_player_ranking",
                        columnList = "ranking"
                )
        }
)
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Player {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    @Column(nullable = false)
    private String name;


    private String country;


    private Integer age;


    private Integer ranking;


    private Double eloRating;


    private String dominantHand;



    @OneToMany(
            mappedBy = "player",
            cascade = CascadeType.ALL
    )
    private List<PlayerStatistics> statistics;



    @OneToMany(
            mappedBy = "player",
            cascade = CascadeType.ALL
    )
    private List<RankingHistory> rankingHistory;

}