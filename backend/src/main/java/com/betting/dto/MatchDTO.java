package com.betting.dto;

import jakarta.validation.constraints.NotNull;

import java.time.LocalDateTime;


public record MatchDTO(

        Long id,

        @NotNull
        Long playerAId,

        @NotNull
        Long playerBId,

        Long winnerId,

        @NotNull
        LocalDateTime date,

        @NotNull
        String surface

){}