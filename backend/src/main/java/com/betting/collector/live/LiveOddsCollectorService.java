package com.betting.collector.live;

import com.betting.collector.api.OddsApiClient;
import com.betting.collector.config.DataCollectionProperties;
import com.betting.collector.exception.DataCollectionException;
import com.betting.collector.model.CollectedOdds;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LiveOddsCollectorService {

    private static final Logger log = LoggerFactory.getLogger(LiveOddsCollectorService.class);

    private final OddsApiClient oddsApiClient;
    private final DataCollectionProperties properties;

    public LiveOddsCollectorService(
            OddsApiClient oddsApiClient,
            DataCollectionProperties properties
    ) {
        this.oddsApiClient = oddsApiClient;
        this.properties = properties;
    }

    @Scheduled(cron = "${data-collection.scheduling.live-odds-cron}")
    public void collectScheduled() {
        if (!properties.enabled()) {
            log.debug("Live odds collection skipped because data collection is disabled");
            return;
        }

        collectOdds();
    }

    public List<CollectedOdds> collectOdds() {
        try {
            log.info("Starting live odds collection");

            List<CollectedOdds> odds = oddsApiClient.fetchOdds();

            log.info("Live odds collection completed: {} odd(s) collected", odds.size());

            return odds;
        } catch (Exception exception) {
            log.error("Live odds collection failed", exception);
            throw new DataCollectionException("Unable to collect live odds", exception);
        }
    }
}
