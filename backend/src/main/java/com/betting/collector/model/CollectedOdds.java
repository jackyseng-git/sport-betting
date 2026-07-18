package com.betting.collector.model;

import java.time.LocalDateTime;

public record CollectedOdds(
        String externalMatchId,
        String bookmaker,
        String playerExternalId,
        double decimalOdd,
        LocalDateTime timestamp
) {
}
