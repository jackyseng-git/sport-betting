package com.betting.analysis;

import com.betting.entity.Player;
import org.springframework.stereotype.Component;

@Component
public class RankingProbabilityCalculator {

    private static final int DEFAULT_RANKING = 500;

    public double calculateProbability(Player playerA, Player playerB) {
        int rankingA = playerA.getRanking() != null ? playerA.getRanking() : DEFAULT_RANKING;
        int rankingB = playerB.getRanking() != null ? playerB.getRanking() : DEFAULT_RANKING;

        double scoreA = 1.0 / rankingA;
        double scoreB = 1.0 / rankingB;

        return scoreA / (scoreA + scoreB);
    }
}
