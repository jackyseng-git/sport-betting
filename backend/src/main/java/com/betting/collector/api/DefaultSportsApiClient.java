package com.betting.collector.api;

import com.betting.collector.config.DataCollectionProperties;
import com.betting.collector.model.CollectedMatch;
import com.betting.collector.model.CollectedPlayerStatistics;
import com.betting.collector.model.CollectedRanking;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.List;

@Component
public class DefaultSportsApiClient implements SportsApiClient {

    private static final Logger log = LoggerFactory.getLogger(DefaultSportsApiClient.class);

    private final DataCollectionProperties properties;

    public DefaultSportsApiClient(DataCollectionProperties properties) {
        this.properties = properties;
    }

    @Override
    public List<CollectedMatch> fetchUpcomingMatches(LocalDate from, LocalDate to) {
        log.info(
                "Fetching upcoming matches from sports API between {} and {} using base URL {}",
                from,
                to,
                properties.sportsApi().baseUrl()
        );

        return List.of();
    }

    @Override
    public List<CollectedMatch> fetchHistoricalResults(LocalDate from, LocalDate to) {
        log.info(
                "Fetching historical match results from sports API between {} and {} using base URL {}",
                from,
                to,
                properties.sportsApi().baseUrl()
        );

        return List.of();
    }

    @Override
    public List<CollectedRanking> fetchRankings() {
        log.info(
                "Fetching rankings from sports API using base URL {}",
                properties.sportsApi().baseUrl()
        );

        return List.of();
    }

    @Override
    public List<CollectedPlayerStatistics> fetchPlayerStatistics() {
        log.info(
                "Fetching player statistics from sports API using base URL {}",
                properties.sportsApi().baseUrl()
        );

        return List.of();
    }
}
