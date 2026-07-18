package com.betting.collector.model;

import java.time.LocalDate;

public record CollectedRanking(
        String playerExternalId,
        Integer ranking,
        LocalDate date
) {
}
