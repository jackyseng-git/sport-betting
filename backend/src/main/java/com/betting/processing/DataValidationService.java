package com.betting.processing;

import com.betting.collector.model.CollectedMatch;
import com.betting.collector.model.CollectedOdds;
import com.betting.collector.model.CollectedPlayerStatistics;
import com.betting.entity.Player;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
public class DataValidationService {

    public boolean isValidPlayer(Player player) {
        return validatePlayer(player).isEmpty();
    }

    public List<String> validatePlayer(Player player) {
        List<String> errors = new ArrayList<>();

        if (player == null) {
            errors.add("Player must not be null");
            return errors;
        }

        if (player.getName() == null || player.getName().isBlank()) {
            errors.add("Player name is required");
        }

        if (player.getAge() != null && player.getAge() < 1) {
            errors.add("Player age must be positive");
        }

        if (player.getRanking() != null && player.getRanking() < 1) {
            errors.add("Player ranking must be positive");
        }

        if (player.getEloRating() != null && player.getEloRating() < 0) {
            errors.add("Player ELO rating must not be negative");
        }

        return errors;
    }

    public boolean isValidCollectedMatch(CollectedMatch match) {
        return validateCollectedMatch(match).isEmpty();
    }

    public List<String> validateCollectedMatch(CollectedMatch match) {
        List<String> errors = new ArrayList<>();

        if (match == null) {
            errors.add("Collected match must not be null");
            return errors;
        }

        if (match.externalId() == null || match.externalId().isBlank()) {
            errors.add("Match external id is required");
        }

        if (match.playerAExternalId() == null || match.playerAExternalId().isBlank()) {
            errors.add("Player A external id is required");
        }

        if (match.playerBExternalId() == null || match.playerBExternalId().isBlank()) {
            errors.add("Player B external id is required");
        }

        if (match.playerAExternalId() != null
                && match.playerAExternalId().equals(match.playerBExternalId())) {
            errors.add("A match cannot have the same player on both sides");
        }

        if (match.date() == null) {
            errors.add("Match date is required");
        }

        return errors;
    }

    public boolean isValidOdds(CollectedOdds odds) {
        return validateOdds(odds).isEmpty();
    }

    public List<String> validateOdds(CollectedOdds odds) {
        List<String> errors = new ArrayList<>();

        if (odds == null) {
            errors.add("Odds must not be null");
            return errors;
        }

        if (odds.externalMatchId() == null || odds.externalMatchId().isBlank()) {
            errors.add("Odds match external id is required");
        }

        if (odds.playerExternalId() == null || odds.playerExternalId().isBlank()) {
            errors.add("Odds player external id is required");
        }

        if (odds.bookmaker() == null || odds.bookmaker().isBlank()) {
            errors.add("Bookmaker is required");
        }

        if (odds.decimalOdd() <= 1.0) {
            errors.add("Decimal odd must be greater than 1.0");
        }

        if (odds.timestamp() != null && odds.timestamp().isAfter(LocalDateTime.now().plusMinutes(5))) {
            errors.add("Odds timestamp cannot be in the future");
        }

        return errors;
    }

    public boolean isValidPlayerStatistics(CollectedPlayerStatistics statistics) {
        return validatePlayerStatistics(statistics).isEmpty();
    }

    public List<String> validatePlayerStatistics(CollectedPlayerStatistics statistics) {
        List<String> errors = new ArrayList<>();

        if (statistics == null) {
            errors.add("Player statistics must not be null");
            return errors;
        }

        if (statistics.playerExternalId() == null || statistics.playerExternalId().isBlank()) {
            errors.add("Player external id is required");
        }

        if (isNegative(statistics.matchesPlayed())) {
            errors.add("Matches played must not be negative");
        }

        if (isNegative(statistics.wins())) {
            errors.add("Wins must not be negative");
        }

        if (isNegative(statistics.losses())) {
            errors.add("Losses must not be negative");
        }

        if (isNegative(statistics.aces())) {
            errors.add("Aces must not be negative");
        }

        if (isNegative(statistics.breakPointsSaved())) {
            errors.add("Break points saved must not be negative");
        }

        if (statistics.firstServePercentage() != null
                && (statistics.firstServePercentage() < 0 || statistics.firstServePercentage() > 100)) {
            errors.add("First serve percentage must be between 0 and 100");
        }

        return errors;
    }

    private boolean isNegative(Integer value) {
        return value != null && value < 0;
    }
}
