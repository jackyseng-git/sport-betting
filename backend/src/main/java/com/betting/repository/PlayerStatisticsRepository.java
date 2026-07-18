package com.betting.repository;


import com.betting.entity.PlayerStatistics;
import org.springframework.data.jpa.repository.JpaRepository;


public interface PlayerStatisticsRepository
        extends JpaRepository<PlayerStatistics, Long> {

}