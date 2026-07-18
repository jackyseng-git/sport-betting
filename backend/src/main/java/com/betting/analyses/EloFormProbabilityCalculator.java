package com.betting.analysis;

import com.betting.entity.Player;
import com.betting.entity.PlayerStatistics;
import org.springframework.stereotype.Component;

@Component
public class EloFormProbabilityCalculator {

    public double calculateProbability(Player playerA, Player playerB) {
        double formA = calculateWinRate(playerA);
        double formB = calculateWinRate(playerB);

        if (formA == 0.0 && formB == 0.0) {
            return 0.5;
        }

        return formA / (formA + formB);
    }

    private double calculateWinRate(Player player) {
        if (player.getStatistics() == null || player.getStatistics().isEmpty()) {
            return 0.0;
        }

        PlayerStatistics statistics = player.getStatistics().getFirst();

        if (statistics.getMatchesPlayed() == null || statistics.getMatchesPlayed() == 0) {
            return 0.0;
        }

        int wins = statistics.getWins() != null ? statistics.getWins() : 0;

        return (double) wins / statistics.getMatchesPlayed();
    }
}
