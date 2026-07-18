package com.betting.analysis;

import com.betting.entity.Player;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class RankingProbabilityCalculatorTests {

    private final RankingProbabilityCalculator rankingAnalyzer = new RankingProbabilityCalculator();

    @Test
    void shouldFavorBetterRankedPlayer() {
        Player playerA = Player.builder()
                .name("Sinner")
                .ranking(1)
                .build();

        Player playerB = Player.builder()
                .name("Alcaraz")
                .ranking(3)
                .build();

        double probability = rankingAnalyzer.calculateProbability(playerA, playerB);

        assertThat(probability).isGreaterThan(0.5);
    }
}
