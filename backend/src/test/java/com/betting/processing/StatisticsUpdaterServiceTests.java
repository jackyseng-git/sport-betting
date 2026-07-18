package com.betting.processing;

import com.betting.collector.model.CollectedPlayerStatistics;
import com.betting.entity.Player;
import com.betting.entity.PlayerStatistics;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class StatisticsUpdaterServiceTests {

    private final StatisticsUpdaterService statisticsUpdater = new StatisticsUpdaterService();

    @Test
    void shouldUpdatePlayerStatistics() {
        Player player = Player.builder()
                .name("Jannik Sinner")
                .build();

        CollectedPlayerStatistics collectedStatistics = new CollectedPlayerStatistics(
                "player-1",
                10,
                8,
                2,
                40,
                65.5,
                12
        );

        PlayerStatistics statistics = statisticsUpdater.updatePlayerStatistics(
                player,
                null,
                collectedStatistics
        );

        assertThat(statistics.getPlayer()).isEqualTo(player);
        assertThat(statistics.getMatchesPlayed()).isEqualTo(10);
        assertThat(statistics.getWins()).isEqualTo(8);
        assertThat(statistics.getLosses()).isEqualTo(2);
        assertThat(statistics.getAces()).isEqualTo(40);
        assertThat(statistics.getFirstServePercentage()).isEqualTo(65.5);
        assertThat(statistics.getBreakPointsSaved()).isEqualTo(12);
    }

    @Test
    void shouldRecalculateRankingsFromEloRating() {
        Player firstPlayer = Player.builder()
                .name("Player A")
                .eloRating(2000.0)
                .build();

        Player secondPlayer = Player.builder()
                .name("Player B")
                .eloRating(2500.0)
                .build();

        Player thirdPlayer = Player.builder()
                .name("Player C")
                .eloRating(2200.0)
                .build();

        statisticsUpdater.recalculateRankings(
                List.of(firstPlayer, secondPlayer, thirdPlayer)
        );

        assertThat(secondPlayer.getRanking()).isEqualTo(1);
        assertThat(thirdPlayer.getRanking()).isEqualTo(2);
        assertThat(firstPlayer.getRanking()).isEqualTo(3);
    }

    @Test
    void shouldCalculateWinRate() {
        PlayerStatistics statistics = PlayerStatistics.builder()
                .matchesPlayed(10)
                .wins(7)
                .build();

        double winRate = statisticsUpdater.calculateWinRate(statistics);

        assertThat(winRate).isEqualTo(0.7);
    }
}
