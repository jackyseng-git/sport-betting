package com.betting.repository;


import com.betting.entity.Tournament;
import org.springframework.data.jpa.repository.JpaRepository;


public interface TournamentRepository
        extends JpaRepository<Tournament, Long> {

}