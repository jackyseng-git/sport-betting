package com.betting.repository;


import com.betting.entity.Player;
import org.springframework.data.jpa.repository.JpaRepository;


public interface PlayerRepository
        extends JpaRepository<Player, Long> {

}