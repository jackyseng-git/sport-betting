package com.betting.processing;

import com.betting.collector.model.CollectedMatch;
import com.betting.collector.model.CollectedOdds;
import com.betting.entity.Player;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Service
public class DuplicatePlayerMergerService {

    private final DataNormalizationService dataNormalizer;

    public DuplicatePlayerMergerService(DataNormalizationService dataNormalizer) {
        this.dataNormalizer = dataNormalizer;
    }

    public List<Player> mergeDuplicatePlayers(List<Player> players) {
        if (players == null || players.isEmpty()) {
            return List.of();
        }

        Map<String, Player> uniquePlayers = new LinkedHashMap<>();

        for (Player player : players) {
            if (player == null) {
                continue;
            }

            String key = buildPlayerKey(player);
            Player existingPlayer = uniquePlayers.get(key);

            if (existingPlayer == null) {
                uniquePlayers.put(key, player);
            } else {
                mergePlayer(existingPlayer, player);
            }
        }

        return new ArrayList<>(uniquePlayers.values());
    }

    public List<CollectedMatch> removeDuplicateMatches(List<CollectedMatch> matches) {
        if (matches == null || matches.isEmpty()) {
            return List.of();
        }

        Map<String, CollectedMatch> uniqueMatches = new LinkedHashMap<>();

        for (CollectedMatch match : matches) {
            if (match == null) {
                continue;
            }

            String key = match.externalId() != null && !match.externalId().isBlank()
                    ? match.externalId().trim()
                    : match.playerAExternalId() + "|" + match.playerBExternalId() + "|" + match.date();

            uniqueMatches.putIfAbsent(key, match);
        }

        return new ArrayList<>(uniqueMatches.values());
    }

    public List<CollectedOdds> removeDuplicateOdds(List<CollectedOdds> odds) {
        if (odds == null || odds.isEmpty()) {
            return List.of();
        }

        Map<String, CollectedOdds> uniqueOdds = new LinkedHashMap<>();

        for (CollectedOdds odd : odds) {
            if (odd == null) {
                continue;
            }

            String key = odd.externalMatchId()
                    + "|"
                    + odd.playerExternalId()
                    + "|"
                    + odd.bookmaker()
                    + "|"
                    + odd.timestamp();

            uniqueOdds.putIfAbsent(key, odd);
        }

        return new ArrayList<>(uniqueOdds.values());
    }

    private String buildPlayerKey(Player player) {
        String normalizedName = dataNormalizer.normalizePlayerName(player.getName());
        String country = player.getCountry() == null ? "" : player.getCountry().trim().toUpperCase();

        return normalizedName + "|" + country;
    }

    private void mergePlayer(Player target, Player source) {
        if (target.getCountry() == null || target.getCountry().isBlank()) {
            target.setCountry(source.getCountry());
        }

        if (target.getAge() == null) {
            target.setAge(source.getAge());
        }

        if (target.getRanking() == null) {
            target.setRanking(source.getRanking());
        } else if (source.getRanking() != null) {
            target.setRanking(Math.min(target.getRanking(), source.getRanking()));
        }

        if (target.getEloRating() == null) {
            target.setEloRating(source.getEloRating());
        } else if (source.getEloRating() != null) {
            target.setEloRating(Math.max(target.getEloRating(), source.getEloRating()));
        }

        if (target.getDominantHand() == null || target.getDominantHand().isBlank()) {
            target.setDominantHand(source.getDominantHand());
        }
    }
}
