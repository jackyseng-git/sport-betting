package com.betting.service;


import com.betting.dto.PlayerDTO;
import com.betting.entity.Player;
import com.betting.repository.PlayerRepository;
import com.betting.exception.BusinessException;

import org.springframework.stereotype.Service;

import java.util.List;


@Service
public class PlayerService {


    private final PlayerRepository repository;


    public PlayerService(PlayerRepository repository){
        this.repository = repository;
    }



    public List<Player> findAll(){

        return repository.findAll();

    }



    public Player create(PlayerDTO dto){

        if(dto.name()==null){
            throw new BusinessException("Player name required");
        }


        Player player = new Player();

        return repository.save(player);

    }

}