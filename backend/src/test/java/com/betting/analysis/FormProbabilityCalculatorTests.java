package com.betting.analysis;

import com.betting.entity.Player;
import com.betting.entity.PlayerStatistics;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class FormProbabilityCalculatorTests {

    private final FormProbabilityCalculator formAnalyzer = new FormProbabilityCalculator();

    @Test
    void shouldFavorPlayerWithBetterRecentForm() {
        Player playerA = Player.builder()
                .name("Sinner")
                .statistics(List.of(PlayerStatistics.builder()
                        .matchesPlayed(10)
                        .wins(8)
                        .build()))
                .build();

        Player playerB = Player.builder()
                .name("Alcaraz")
                .statistics(List.of(PlayerStatistics.builder()
                        .matchesPlayed(10)
                        .wins(5)
                        .build()))
                .build();

        double probability = formAnalyzer.calculateProbability(playerA, playerB);

        assertThat(probability).isGreaterThan(0.5);
    }

    @Test
    void shouldReturnNeutralProbabilityWithoutStatistics() {
        Player playerA = Player.builder()
                .name("Player A")
                .build();

        Player playerB = Player.builder()
                .name("Player B")
                .build();

        double probability = formAnalyzer.calculateProbability(playerA, playerB);

        assertThat(probability).isEqualTo(0.5);
    }
}
