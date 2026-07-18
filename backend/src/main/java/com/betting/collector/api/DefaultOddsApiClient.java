package com.betting.collector.api;

import com.betting.collector.config.DataCollectionProperties;
import com.betting.collector.model.CollectedOdds;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class DefaultOddsApiClient implements OddsApiClient {

    private static final Logger log = LoggerFactory.getLogger(DefaultOddsApiClient.class);

    private final DataCollectionProperties properties;

    public DefaultOddsApiClient(DataCollectionProperties properties) {
        this.properties = properties;
    }

    @Override
    public List<CollectedOdds> fetchOdds() {
        log.info(
                "Fetching odds from odds API using base URL {}",
                properties.oddsApi().baseUrl()
        );

        return List.of();
    }
}
