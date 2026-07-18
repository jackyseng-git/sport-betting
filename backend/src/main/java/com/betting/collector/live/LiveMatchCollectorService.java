package com.betting.collector.live;

import com.betting.collector.api.SportsApiClient;
import com.betting.collector.config.DataCollectionProperties;
import com.betting.collector.exception.DataCollectionException;
import com.betting.collector.model.CollectedMatch;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class LiveMatchCollectorService {

    private static final Logger log = LoggerFactory.getLogger(LiveMatchCollectorService.class);

    private final SportsApiClient sportsApiClient;
    private final DataCollectionProperties properties;

    public LiveMatchCollectorService(
            SportsApiClient sportsApiClient,
            DataCollectionProperties properties
    ) {
        this.sportsApiClient = sportsApiClient;
        this.properties = properties;
    }

    @Scheduled(cron = "${data-collection.scheduling.live-matches-cron}")
    public void collectScheduled() {
        if (!properties.enabled()) {
            log.debug("Live match collection skipped because data collection is disabled");
            return;
        }

        collectUpcomingMatches();
    }

    public List<CollectedMatch> collectUpcomingMatches() {
        try {
            LocalDate from = LocalDate.now();
            LocalDate to = from.plusDays(7);

            log.info("Starting live match collection from {} to {}", from, to);

            List<CollectedMatch> matches = sportsApiClient.fetchUpcomingMatches(from, to);

            log.info("Live match collection completed: {} match(es) collected", matches.size());

            return matches;
        } catch (Exception exception) {
            log.error("Live match collection failed", exception);
            throw new DataCollectionException("Unable to collect upcoming matches", exception);
        }
    }
}
