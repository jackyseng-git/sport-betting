package com.betting.entity;


import jakarta.persistence.*;
import lombok.*;


@Entity
@Table(name = "predictions")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Prediction {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;



    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(
            name = "match_id",
            nullable = false
    )
    private Match match;



    private Double probabilityA;


    private Double probabilityB;


    private Double confidence;


    private String risk;

}