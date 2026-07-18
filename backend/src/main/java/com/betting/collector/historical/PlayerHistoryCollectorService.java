package com.betting.collector.historical;

import com.betting.collector.api.SportsApiClient;
import com.betting.collector.config.DataCollectionProperties;
import com.betting.collector.exception.DataCollectionException;
import com.betting.collector.model.CollectedPlayerStatistics;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PlayerHistoryCollectorService {

    private static final Logger log = LoggerFactory.getLogger(PlayerHistoryCollectorService.class);

    private final SportsApiClient sportsApiClient;
    private final DataCollectionProperties properties;

    public PlayerHistoryCollectorService(
            SportsApiClient sportsApiClient,
            DataCollectionProperties properties
    ) {
        this.sportsApiClient = sportsApiClient;
        this.properties = properties;
    }

    @Scheduled(cron = "${data-collection.scheduling.player-history-cron}")
    public void collectScheduled() {
        if (!properties.enabled()) {
            log.debug("Player history collection skipped because data collection is disabled");
            return;
        }

        collectPlayerStatistics();
    }

    public List<CollectedPlayerStatistics> collectPlayerStatistics() {
        try {
            log.info("Starting player statistics collection");

            List<CollectedPlayerStatistics> statistics = sportsApiClient.fetchPlayerStatistics();

            log.info("Player statistics collection completed: {} record(s) collected", statistics.size());

            return statistics;
        } catch (Exception exception) {
            log.error("Player statistics collection failed", exception);
            throw new DataCollectionException("Unable to collect player statistics", exception);
        }
    }
}
