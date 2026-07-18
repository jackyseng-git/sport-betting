package com.betting.service;


import com.betting.entity.Match;
import com.betting.repository.MatchRepository;

import org.springframework.stereotype.Service;

import java.util.List;


@Service
public class MatchService {


    private final MatchRepository repository;


    public MatchService(MatchRepository repository){
        this.repository=repository;
    }



    public List<Match> findAll(){

        return repository.findAll();

    }



    public Match create(Match match){

        return repository.save(match);

    }

}