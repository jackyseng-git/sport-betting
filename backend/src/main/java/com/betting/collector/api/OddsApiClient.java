package com.betting.collector.api;

import com.betting.collector.model.CollectedOdds;

import java.util.List;

public interface OddsApiClient {

    List<CollectedOdds> fetchOdds();
}
