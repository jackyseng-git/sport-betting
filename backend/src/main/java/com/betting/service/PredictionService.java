package com.betting.service;


import com.betting.entity.Prediction;
import com.betting.repository.PredictionRepository;

import org.springframework.stereotype.Service;

import java.util.List;


@Service
public class PredictionService {


    private final PredictionRepository repository;


    public PredictionService(PredictionRepository repository){
        this.repository=repository;
    }



    public List<Prediction> findAll(){

        return repository.findAll();

    }



    public Prediction create(Prediction prediction){

        return repository.save(prediction);

    }

}