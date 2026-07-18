package com.betting.collector.model;

import java.time.LocalDate;

public record CollectedMatch(
        String externalId,
        String tournamentName,
        String playerAExternalId,
        String playerBExternalId,
        LocalDate date,
        String status,
        String score,
        String winnerExternalId
) {
}
