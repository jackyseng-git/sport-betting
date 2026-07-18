package com.betting.processing;

import com.betting.collector.model.CollectedMatch;
import com.betting.collector.model.CollectedOdds;
import com.betting.entity.Player;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.time.LocalDateTime;

import static org.assertj.core.api.Assertions.assertThat;

class DataValidationServiceTests {

    private final DataValidationService dataValidator = new DataValidationService();

    @Test
    void shouldValidateCorrectPlayer() {
        Player player = Player.builder()
                .name("Carlos Alcaraz")
                .age(22)
                .ranking(1)
                .eloRating(2400.0)
                .build();

        assertThat(dataValidator.isValidPlayer(player)).isTrue();
    }

    @Test
    void shouldRejectPlayerWithoutName() {
        Player player = Player.builder()
                .name(" ")
                .age(22)
                .build();

        assertThat(dataValidator.validatePlayer(player))
                .contains("Player name is required");
    }

    @Test
    void shouldValidateCollectedMatch() {
        CollectedMatch match = new CollectedMatch(
                "match-1",
                "ATP",
                "player-a",
                "player-b",
                LocalDate.now(),
                "SCHEDULED",
                null,
                null
        );

        assertThat(dataValidator.isValidCollectedMatch(match)).isTrue();
    }

    @Test
    void shouldRejectOddsWithInvalidDecimalOdd() {
        CollectedOdds odds = new CollectedOdds(
                "match-1",
                "bookmaker",
                "player-a",
                1.0,
                LocalDateTime.now()
        );

        assertThat(dataValidator.validateOdds(odds))
                .contains("Decimal odd must be greater than 1.0");
    }
}
