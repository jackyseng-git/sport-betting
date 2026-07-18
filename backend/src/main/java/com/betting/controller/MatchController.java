package com.betting.controller;


import com.betting.entity.Match;
import com.betting.service.MatchService;

import jakarta.validation.Valid;

import org.springframework.web.bind.annotation.*;


import java.util.List;


@RestController
@RequestMapping("/api/matches")
public class MatchController {


    private final MatchService service;


    public MatchController(MatchService service){
        this.service=service;
    }



    @GetMapping
    public List<Match> getAll(){

        return service.findAll();

    }



    @PostMapping
    public Match create(
            @Valid @RequestBody Match match
    ){

        return service.create(match);

    }

}