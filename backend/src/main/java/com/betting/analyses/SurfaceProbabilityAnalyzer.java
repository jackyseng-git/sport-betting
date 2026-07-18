package com.betting.analysis;

import com.betting.entity.Match;
import com.betting.entity.Player;
import org.springframework.stereotype.Component;

@Component
public class SurfaceProbabilityAnalyzer {

    public double calculateProbability(Match match) {
        Player playerA = match.getPlayerA();
        Player playerB = match.getPlayerB();

        if (match.getTournament() == null || match.getTournament().getSurface() == null) {
            return 0.5;
        }

        String surface = match.getTournament().getSurface().toLowerCase();

        double scoreA = calculateSurfaceScore(playerA, surface);
        double scoreB = calculateSurfaceScore(playerB, surface);

        if (scoreA == scoreB) {
            return 0.5;
        }

        return scoreA / (scoreA + scoreB);
    }

    private double calculateSurfaceScore(Player player, String surface) {
        double baseScore = player.getEloRating() != null ? player.getEloRating() : 1500.0;

        if (player.getDominantHand() != null && "LEFT".equalsIgnoreCase(player.getDominantHand())) {
            baseScore += switch (surface) {
                case "clay" -> 35.0;
                case "grass" -> 20.0;
                default -> 10.0;
            };
        }

        return baseScore;
    }
}
