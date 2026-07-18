package com.betting.collector.historical;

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
public class HistoricalMatchCollectorService {

    private static final Logger log = LoggerFactory.getLogger(HistoricalMatchCollectorService.class);

    private final SportsApiClient sportsApiClient;
    private final DataCollectionProperties properties;

    public HistoricalMatchCollectorService(
            SportsApiClient sportsApiClient,
            DataCollectionProperties properties
    ) {
        this.sportsApiClient = sportsApiClient;
        this.properties = properties;
    }

    @Scheduled(cron = "${data-collection.scheduling.historical-matches-cron}")
    public void collectScheduled() {
        if (!properties.enabled()) {
            log.debug("Historical match collection skipped because data collection is disabled");
            return;
        }

        collectHistoricalResults();
    }

    public List<CollectedMatch> collectHistoricalResults() {
        try {
            LocalDate to = LocalDate.now().minusDays(1);
            LocalDate from = to.minusDays(30);

            log.info("Starting historical match collection from {} to {}", from, to);

            List<CollectedMatch> matches = sportsApiClient.fetchHistoricalResults(from, to);

            log.info("Historical match collection completed: {} result(s) collected", matches.size());

            return matches;
        } catch (Exception exception) {
            log.error("Historical match collection failed", exception);
            throw new DataCollectionException("Unable to collect historical match results", exception);
        }
    }
}
