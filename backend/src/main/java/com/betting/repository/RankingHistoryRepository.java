package com.betting.repository;


import com.betting.entity.RankingHistory;
import org.springframework.data.jpa.repository.JpaRepository;


public interface RankingHistoryRepository
        extends JpaRepository<RankingHistory, Long> {

}