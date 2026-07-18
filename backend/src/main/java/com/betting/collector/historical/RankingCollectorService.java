package com.betting.collector.historical;

import com.betting.collector.api.SportsApiClient;
import com.betting.collector.config.DataCollectionProperties;
import com.betting.collector.exception.DataCollectionException;
import com.betting.collector.model.CollectedRanking;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RankingCollectorService {

    private static final Logger log = LoggerFactory.getLogger(RankingCollectorService.class);

    private final SportsApiClient sportsApiClient;
    private final DataCollectionProperties properties;

    public RankingCollectorService(
            SportsApiClient sportsApiClient,
            DataCollectionProperties properties
    ) {
        this.sportsApiClient = sportsApiClient;
        this.properties = properties;
    }

    @Scheduled(cron = "${data-collection.scheduling.rankings-cron}")
    public void collectScheduled() {
        if (!properties.enabled()) {
            log.debug("Ranking collection skipped because data collection is disabled");
            return;
        }

        collectRankings();
    }

    public List<CollectedRanking> collectRankings() {
        try {
            log.info("Starting ranking collection");

            List<CollectedRanking> rankings = sportsApiClient.fetchRankings();

            log.info("Ranking collection completed: {} ranking record(s) collected", rankings.size());

            return rankings;
        } catch (Exception exception) {
            log.error("Ranking collection failed", exception);
            throw new DataCollectionException("Unable to collect rankings", exception);
        }
    }
}
