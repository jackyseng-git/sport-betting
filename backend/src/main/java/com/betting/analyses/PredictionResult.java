package com.betting.analysis;

public record PredictionResult(
        String playerA,
        String playerB,
        int probabilityA,
        int probabilityB,
        int confidence
) {
}
