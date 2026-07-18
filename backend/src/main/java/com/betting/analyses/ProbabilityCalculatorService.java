package com.betting.analysis;

import com.betting.entity.Match;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProbabilityCalculatorService {

    private static final double ELO_WEIGHT = 0.40;
    private static final double FORM_WEIGHT = 0.20;
    private static final double SURFACE_WEIGHT = 0.20;
    private static final double H2H_WEIGHT = 0.10;
    private static final double RANKING_WEIGHT = 0.10;

    private final EloProbabilityCalculator eloCalculator;
    private final FormProbabilityCalculator formAnalyzer;
    private final SurfaceProbabilityAnalyzer surfaceAnalyzer;
    private final HeadToHeadProbabilityCalculator headToHeadAnalyzer;
    private final RankingProbabilityCalculator rankingAnalyzer;

    public ProbabilityCalculatorService(
            EloProbabilityCalculator eloCalculator,
            FormProbabilityCalculator formAnalyzer,
            SurfaceProbabilityAnalyzer surfaceAnalyzer,
            HeadToHeadProbabilityCalculator headToHeadAnalyzer,
            RankingProbabilityCalculator rankingAnalyzer
    ) {
        this.eloCalculator = eloCalculator;
        this.formAnalyzer = formAnalyzer;
        this.surfaceAnalyzer = surfaceAnalyzer;
        this.headToHeadAnalyzer = headToHeadAnalyzer;
        this.rankingAnalyzer = rankingAnalyzer;
    }

    public PredictionResult calculate(Match match, List<Match> historicalMatches) {
        double eloProbability = eloCalculator.calculateProbability(match.getPlayerA(), match.getPlayerB());
        double formProbability = formAnalyzer.calculateProbability(match.getPlayerA(), match.getPlayerB());
        double surfaceProbability = surfaceAnalyzer.calculateProbability(match);
        double h2hProbability = headToHeadAnalyzer.calculateProbability(
                match.getPlayerA(),
                match.getPlayerB(),
                historicalMatches
        );
        double rankingProbability = rankingAnalyzer.calculateProbability(match.getPlayerA(), match.getPlayerB());

        double probabilityA = eloProbability * ELO_WEIGHT
                + formProbability * FORM_WEIGHT
                + surfaceProbability * SURFACE_WEIGHT
                + h2hProbability * H2H_WEIGHT
                + rankingProbability * RANKING_WEIGHT;

        int roundedProbabilityA = (int) Math.round(probabilityA * 100);
        int roundedProbabilityB = 100 - roundedProbabilityA;

        return new PredictionResult(
                match.getPlayerA().getName(),
                match.getPlayerB().getName(),
                roundedProbabilityA,
                roundedProbabilityB,
                calculateConfidence(
                        eloProbability,
                        formProbability,
                        surfaceProbability,
                        h2hProbability,
                        rankingProbability
                )
        );
    }

    private int calculateConfidence(
            double eloProbability,
            double formProbability,
            double surfaceProbability,
            double h2hProbability,
            double rankingProbability
    ) {
        double averageDistanceFromNeutral = (
                Math.abs(eloProbability - 0.5)
                        + Math.abs(formProbability - 0.5)
                        + Math.abs(surfaceProbability - 0.5)
                        + Math.abs(h2hProbability - 0.5)
                        + Math.abs(rankingProbability - 0.5)
        ) / 5.0;

        return Math.max(1, Math.min(10, (int) Math.round(averageDistanceFromNeutral * 20)));
    }
}