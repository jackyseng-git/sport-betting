package com.betting.dto;

import jakarta.validation.constraints.*;

public record PredictionDTO(

        Long id,

        @NotNull
        Long matchId,

        @DecimalMin("0.0")
        @DecimalMax("1.0")
        Double probabilityPlayerA,


        @DecimalMin("0.0")
        @DecimalMax("1.0")
        Double probabilityPlayerB,


        Double confidenceScore,


        String riskLevel

){}