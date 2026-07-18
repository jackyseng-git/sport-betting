package com.betting.analysis;

import com.betting.entity.Player;
import org.springframework.stereotype.Component;

@Component
public class EloProbabilityCalculator {

    private static final double DEFAULT_ELO = 1500.0;

    public double calculateProbability(Player playerA, Player playerB) {
        double eloA = playerA.getEloRating() != null ? playerA.getEloRating() : DEFAULT_ELO;
        double eloB = playerB.getEloRating() != null ? playerB.getEloRating() : DEFAULT_ELO;

        return 1.0 / (1.0 + Math.pow(10.0, (eloB - eloA) / 400.0));
    }
}
