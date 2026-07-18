package com.betting.analysis;

import com.betting.entity.Match;
import com.betting.entity.Player;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class HeadToHeadProbabilityCalculator {

    public double calculateProbability(Player playerA, Player playerB, List<Match> historicalMatches) {
        if (historicalMatches == null || historicalMatches.isEmpty()) {
            return 0.5;
        }

        int winsA = 0;
        int winsB = 0;

        for (Match match : historicalMatches) {
            if (!isMatchBetweenPlayers(match, playerA, playerB) || match.getWinner() == null) {
                continue;
            }

            if (isSamePlayer(match.getWinner(), playerA)) {
                winsA++;
            } else if (isSamePlayer(match.getWinner(), playerB)) {
                winsB++;
            }
        }

        if (winsA == 0 && winsB == 0) {
            return 0.5;
        }

        return (double) winsA / (winsA + winsB);
    }

    private boolean isMatchBetweenPlayers(Match match, Player playerA, Player playerB) {
        return isSamePlayer(match.getPlayerA(), playerA) && isSamePlayer(match.getPlayerB(), playerB)
                || isSamePlayer(match.getPlayerA(), playerB) && isSamePlayer(match.getPlayerB(), playerA);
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
