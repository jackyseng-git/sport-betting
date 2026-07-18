package com.betting.processing;

import com.betting.collector.model.CollectedMatch;
import com.betting.entity.Player;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class DuplicatePlayerMergerServiceUnitTest {

    private final DuplicatePlayerMergerService duplicateDetector = new DuplicatePlayerMergerService(new DataNormalizationService());

    @Test
    void shouldMergeDuplicatePlayers() {
        Player firstPlayer = Player.builder()
                .name("Rafael Nadal")
                .country("ES")
                .ranking(5)
                .eloRating(2300.0)
                .build();

        Player duplicatePlayer = Player.builder()
                .name("  rafael   nadal ")
                .country("es")
                .ranking(3)
                .eloRating(2350.0)
                .dominantHand("LEFT")
                .build();

        List<Player> result = duplicateDetector.mergeDuplicatePlayers(
                List.of(firstPlayer, duplicatePlayer)
        );

        assertThat(result).hasSize(1);
        assertThat(result.getFirst().getRanking()).isEqualTo(3);
        assertThat(result.getFirst().getEloRating()).isEqualTo(2350.0);
        assertThat(result.getFirst().getDominantHand()).isEqualTo("LEFT");
    }

    @Test
    void shouldRemoveDuplicateMatchesByExternalId() {
        CollectedMatch firstMatch = new CollectedMatch(
                "match-1",
                "ATP",
                "player-a",
                "player-b",
                LocalDate.now(),
                "SCHEDULED",
                null,
                null
        );

        CollectedMatch duplicateMatch = new CollectedMatch(
                "match-1",
                "ATP",
                "player-a",
                "player-b",
                LocalDate.now(),
                "SCHEDULED",
                null,
                null
        );

        List<CollectedMatch> result = duplicateDetector.removeDuplicateMatches(
                List.of(firstMatch, duplicateMatch)
        );

        assertThat(result).hasSize(1);
    }
}
