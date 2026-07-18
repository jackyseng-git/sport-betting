package com.betting.collector.config;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "data-collection")
public record DataCollectionProperties(
        boolean enabled,
        SportsApi sportsApi,
        OddsApi oddsApi,
        Scheduling scheduling
) {

    public record SportsApi(
            String baseUrl,
            String apiKey,
            int timeoutMs
    ) {
    }

    public record OddsApi(
            String baseUrl,
            String apiKey,
            int timeoutMs
    ) {
    }

    public record Scheduling(
            String liveMatchesCron,
            String liveOddsCron,
            String historicalMatchesCron,
            String playerHistoryCron,
            String rankingsCron
    ) {
    }
}
