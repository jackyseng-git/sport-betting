package com.betting.repository;


import com.betting.entity.Match;
import org.springframework.data.jpa.repository.JpaRepository;


public interface MatchRepository
        extends JpaRepository<Match, Long> {

}