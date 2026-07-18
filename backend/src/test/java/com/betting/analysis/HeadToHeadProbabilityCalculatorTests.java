package com.betting.analysis;

import com.betting.entity.Match;
import com.betting.entity.Player;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class HeadToHeadProbabilityCalculatorTests {

    private final HeadToHeadProbabilityCalculator headToHeadAnalyzer = new HeadToHeadProbabilityCalculator();

    @Test
    void shouldFavorPlayerWithBetterHeadToHeadRecord() {
        Player playerA = Player.builder()
                .id(1L)
                .name("Sinner")
                .build();

        Player playerB = Player.builder()
                .id(2L)
                .name("Alcaraz")
                .build();

        List<Match> historicalMatches = List.of(
                Match.builder().playerA(playerA).playerB(playerB).winner(playerA).build(),
                Match.builder().playerA(playerB).playerB(playerA).winner(playerA).build(),
                Match.builder().playerA(playerA).playerB(playerB).winner(playerB).build()
        );

        double probability = headToHeadAnalyzer.calculateProbability(playerA, playerB, historicalMatches);

        assertThat(probability).isGreaterThan(0.5);
    }

    @Test
    void shouldReturnNeutralProbabilityWithoutHistoricalMatches() {
        Player playerA = Player.builder()
                .name("Player A")
                .build();

        Player playerB = Player.builder()
                .name("Player B")
                .build();

        double probability = headToHeadAnalyzer.calculateProbability(playerA, playerB, List.of());

        assertThat(probability).isEqualTo(0.5);
    }
}
