package com.betting.processing;

import com.betting.collector.model.CollectedMatch;
import com.betting.collector.model.CollectedPlayerStatistics;
import com.betting.entity.Player;
import org.springframework.stereotype.Service;

import java.text.Normalizer;
import java.util.Locale;
import java.util.Objects;

@Service
public class DataNormalizationService {

    public String normalizePlayerName(String rawName) {
        if (rawName == null || rawName.isBlank()) {
            return "";
        }

        String normalized = Normalizer.normalize(rawName, Normalizer.Form.NFD)
                .replaceAll("\\p{M}", "")
                .replaceAll("[^\\p{Alnum}\\s'-]", " ")
                .replaceAll("\\s+", " ")
                .trim()
                .toLowerCase(Locale.ROOT);

        if (normalized.isBlank()) {
            return "";
        }

        String[] parts = normalized.split(" ");
        StringBuilder result = new StringBuilder();

        for (String part : parts) {
            if (!part.isBlank()) {
                if (!result.isEmpty()) {
                    result.append(" ");
                }

                result.append(Character.toUpperCase(part.charAt(0)))
                        .append(part.substring(1));
            }
        }

        return result.toString();
    }

    public Player normalizePlayer(Player player) {
        Objects.requireNonNull(player, "player must not be null");

        player.setName(normalizePlayerName(player.getName()));

        if (player.getCountry() != null) {
            player.setCountry(player.getCountry().trim().toUpperCase(Locale.ROOT));
        }

        if (player.getDominantHand() != null) {
            player.setDominantHand(player.getDominantHand().trim().toUpperCase(Locale.ROOT));
        }

        return player;
    }

    public CollectedMatch normalizeCollectedMatch(CollectedMatch match) {
        Objects.requireNonNull(match, "match must not be null");

        return new CollectedMatch(
                cleanExternalId(match.externalId()),
                cleanText(match.tournamentName()),
                cleanExternalId(match.playerAExternalId()),
                cleanExternalId(match.playerBExternalId()),
                match.date(),
                cleanText(match.status()),
                cleanText(match.score()),
                cleanExternalId(match.winnerExternalId())
        );
    }

    public CollectedPlayerStatistics normalizePlayerStatistics(CollectedPlayerStatistics statistics) {
        Objects.requireNonNull(statistics, "statistics must not be null");

        return new CollectedPlayerStatistics(
                cleanExternalId(statistics.playerExternalId()),
                defaultZero(statistics.matchesPlayed()),
                defaultZero(statistics.wins()),
                defaultZero(statistics.losses()),
                defaultZero(statistics.aces()),
                defaultPercentage(statistics.firstServePercentage()),
                defaultZero(statistics.breakPointsSaved())
        );
    }

    private String cleanExternalId(String value) {
        return value == null ? "" : value.trim();
    }

    private String cleanText(String value) {
        return value == null ? "" : value.trim().replaceAll("\\s+", " ");
    }

    private Integer defaultZero(Integer value) {
        return value == null || value < 0 ? 0 : value;
    }

    private Double defaultPercentage(Double value) {
        if (value == null || value < 0) {
            return 0.0;
        }

        return Math.min(value, 100.0);
    }
}
