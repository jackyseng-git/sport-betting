package com.betting.dto;

import jakarta.validation.constraints.*;

public record PlayerDTO(

        Long id,

        @NotBlank
        String name,

        @NotBlank
        String country,

        @Min(1)
        Integer age,

        Integer ranking,

        Double eloRating,

        @NotBlank
        String dominantHand

) {}