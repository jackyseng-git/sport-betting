package com.betting.controller;


import com.betting.dto.PlayerDTO;
import com.betting.entity.Player;
import com.betting.service.PlayerService;

import jakarta.validation.Valid;

import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/api/players")
public class PlayerController {


    private final PlayerService service;


    public PlayerController(PlayerService service){
        this.service=service;
    }



    @GetMapping
    public List<Player> getAll(){

        return service.findAll();

    }



    @PostMapping
    public Player create(
            @Valid @RequestBody PlayerDTO dto
    ){

        return service.create(dto);

    }

}