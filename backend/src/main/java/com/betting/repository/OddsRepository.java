package com.betting.repository;


import com.betting.entity.Odds;
import org.springframework.data.jpa.repository.JpaRepository;


public interface OddsRepository
        extends JpaRepository<Odds, Long> {

}