package com.betting.processing;

import com.betting.collector.model.CollectedPlayerStatistics;
import com.betting.entity.Player;
import com.betting.entity.PlayerStatistics;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.List;
import java.util.Objects;

@Service
public class StatisticsUpdaterService {

    public PlayerStatistics updatePlayerStatistics(
            Player player,
            PlayerStatistics currentStatistics,
            CollectedPlayerStatistics collectedStatistics
    ) {
        Objects.requireNonNull(player, "player must not be null");
        Objects.requireNonNull(collectedStatistics, "collectedStatistics must not be null");

        PlayerStatistics statistics = currentStatistics == null
                ? PlayerStatistics.builder().player(player).build()
                : currentStatistics;

        statistics.setMatchesPlayed(defaultZero(collectedStatistics.matchesPlayed()));
        statistics.setWins(defaultZero(collectedStatistics.wins()));
        statistics.setLosses(defaultZero(collectedStatistics.losses()));
        statistics.setAces(defaultZero(collectedStatistics.aces()));
        statistics.setFirstServePercentage(defaultDouble(collectedStatistics.firstServePercentage()));
        statistics.setBreakPointsSaved(defaultZero(collectedStatistics.breakPointsSaved()));

        return statistics;
    }

    public void recalculateRankings(List<Player> players) {
        if (players == null || players.isEmpty()) {
            return;
        }

        List<Player> rankedPlayers = players.stream()
                .filter(Objects::nonNull)
                .sorted(
                        Comparator.comparing(
                                Player::getEloRating,
                                Comparator.nullsLast(Comparator.reverseOrder())
                        )
                )
                .toList();

        for (int index = 0; index < rankedPlayers.size(); index++) {
            rankedPlayers.get(index).setRanking(index + 1);
        }
    }

    public double calculateWinRate(PlayerStatistics statistics) {
        if (statistics == null
                || statistics.getMatchesPlayed() == null
                || statistics.getMatchesPlayed() == 0
                || statistics.getWins() == null) {
            return 0.0;
        }

        return statistics.getWins() / (double) statistics.getMatchesPlayed();
    }

    private Integer defaultZero(Integer value) {
        return value == null || value < 0 ? 0 : value;
    }

    private Double defaultDouble(Double value) {
        return value == null || value < 0 ? 0.0 : value;
    }
}
