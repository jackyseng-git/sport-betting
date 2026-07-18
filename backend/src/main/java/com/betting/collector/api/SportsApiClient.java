package com.betting.collector.api;

import com.betting.collector.model.CollectedMatch;
import com.betting.collector.model.CollectedPlayerStatistics;
import com.betting.collector.model.CollectedRanking;

import java.time.LocalDate;
import java.util.List;

public interface SportsApiClient {

    List<CollectedMatch> fetchUpcomingMatches(LocalDate from, LocalDate to);

    List<CollectedMatch> fetchHistoricalResults(LocalDate from, LocalDate to);

    List<CollectedRanking> fetchRankings();

    List<CollectedPlayerStatistics> fetchPlayerStatistics();
}
