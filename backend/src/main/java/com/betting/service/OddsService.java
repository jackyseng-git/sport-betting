package com.betting.service;


import com.betting.entity.Odds;
import com.betting.repository.OddsRepository;

import org.springframework.stereotype.Service;


@Service
public class OddsService {


    private final OddsRepository repository;


    public OddsService(OddsRepository repository){
        this.repository=repository;
    }



    public Odds save(Odds odds){

        return repository.save(odds);

    }

}