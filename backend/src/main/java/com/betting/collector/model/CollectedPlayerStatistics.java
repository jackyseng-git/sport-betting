package com.betting.collector.model;

public record CollectedPlayerStatistics(
        String playerExternalId,
        Integer matchesPlayed,
        Integer wins,
        Integer losses,
        Integer aces,
        Double firstServePercentage,
        Integer breakPointsSaved
) {
}
