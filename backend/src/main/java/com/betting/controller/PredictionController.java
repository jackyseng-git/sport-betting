package com.betting.controller;


import com.betting.entity.Prediction;
import com.betting.service.PredictionService;


import jakarta.validation.Valid;


import org.springframework.web.bind.annotation.*;


import java.util.List;



@RestController
@RequestMapping("/api/predictions")
public class PredictionController {


    private final PredictionService service;


    public PredictionController(PredictionService service){
        this.service=service;
    }



    @GetMapping
    public List<Prediction> getAll(){

        return service.findAll();

    }



    @PostMapping
    public Prediction create(
            @Valid @RequestBody Prediction prediction
    ){

        return service.create(prediction);

    }

}