package com.betting.analysis;

import com.betting.entity.Player;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class EloProbabilityCalculatorTests {

    private final EloProbabilityCalculator eloCalculator = new EloProbabilityCalculator();

    @Test
    void shouldGiveHigherProbabilityToHigherEloPlayer() {
        Player playerA = Player.builder()
                .name("Sinner")
                .eloRating(2200.0)
                .build();

        Player playerB = Player.builder()
                .name("Alcaraz")
                .eloRating(2000.0)
                .build();

        double probability = eloCalculator.calculateProbability(playerA, playerB);

        assertThat(probability).isGreaterThan(0.5);
    }

    @Test
    void shouldReturnNeutralProbabilityWhenEloRatingsAreEqual() {
        Player playerA = Player.builder()
                .name("Player A")
                .eloRating(1500.0)
                .build();

        Player playerB = Player.builder()
                .name("Player B")
                .eloRating(1500.0)
                .build();

        double probability = eloCalculator.calculateProbability(playerA, playerB);

        assertThat(probability).isEqualTo(0.5);
    }
}
