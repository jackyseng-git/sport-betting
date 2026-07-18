package com.betting.analysis;

import com.betting.entity.Match;
import com.betting.entity.Player;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.List;

@Component
public class FatigueScoreCalculator {

    public double calculateFatigueScore(Player player, List<Match> recentMatches, LocalDate referenceDate) {
        if (recentMatches == null || recentMatches.isEmpty() || referenceDate == null) {
            return 0.0;
        }

        long recentMatchCount = recentMatches.stream()
                .filter(match -> match.getDate() != null)
                .filter(match -> isPlayerInMatch(player, match))
                .filter(match -> {
                    long days = ChronoUnit.DAYS.between(match.getDate(), referenceDate);
                    return days >= 0 && days <= 14;
                })
                .count();

        return Math.min(1.0, recentMatchCount / 5.0);
    }

    private boolean isPlayerInMatch(Player player, Match match) {
        return isSamePlayer(player, match.getPlayerA()) || isSamePlayer(player, match.getPlayerB());
    }

    private boolean isSamePlayer(Player first, Player second) {
        if (first == null || second == null) {
            return false;
        }

        if (first.getId() != null && second.getId() != null) {
            return first.getId().equals(second.getId());
        }

        return first.getName() != null && first.getName().equalsIgnoreCase(second.getName());
    }
}
