package com.betting.analysis;

import com.betting.entity.Match;
import com.betting.entity.Player;
import com.betting.entity.PlayerStatistics;
import com.betting.entity.Tournament;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class ProbabilityCalculatorServiceTests {

    private final ProbabilityCalculatorService probabilityEngine = new ProbabilityCalculatorService(
            new EloProbabilityCalculator(),
            new FormProbabilityCalculator(),
            new SurfaceProbabilityAnalyzer(),
            new HeadToHeadProbabilityCalculator(),
            new RankingProbabilityCalculator()
    );

    @Test
    void shouldCalculatePredictionProbabilities() {
        Player playerA = Player.builder()
                .id(1L)
                .name("Sinner")
                .eloRating(2200.0)
                .ranking(1)
                .statistics(List.of(PlayerStatistics.builder()
                        .matchesPlayed(10)
                        .wins(8)
                        .build()))
                .build();

        Player playerB = Player.builder()
                .id(2L)
                .name("Alcaraz")
                .eloRating(2050.0)
                .ranking(3)
                .statistics(List.of(PlayerStatistics.builder()
                        .matchesPlayed(10)
                        .wins(6)
                        .build()))
                .build();

        Tournament tournament = Tournament.builder()
                .name("Australian Open")
                .surface("hard")
                .build();

        Match match = Match.builder()
                .playerA(playerA)
                .playerB(playerB)
                .tournament(tournament)
                .build();

        List<Match> historicalMatches = List.of(
                Match.builder().playerA(playerA).playerB(playerB).winner(playerA).build(),
                Match.builder().playerA(playerB).playerB(playerA).winner(playerB).build()
        );

        PredictionResult result = probabilityEngine.calculate(match, historicalMatches);

        assertThat(result.playerA()).isEqualTo("Sinner");
        assertThat(result.playerB()).isEqualTo("Alcaraz");
        assertThat(result.probabilityA()).isGreaterThan(50);
        assertThat(result.probabilityA() + result.probabilityB()).isEqualTo(100);
        assertThat(result.confidence()).isBetween(1, 10);
    }
}
