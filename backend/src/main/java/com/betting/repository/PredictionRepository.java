package com.betting.repository;


import com.betting.entity.Prediction;
import org.springframework.data.jpa.repository.JpaRepository;


public interface PredictionRepository
        extends JpaRepository<Prediction, Long> {

}