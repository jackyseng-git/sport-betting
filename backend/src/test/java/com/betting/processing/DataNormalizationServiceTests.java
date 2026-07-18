package com.betting.processing;

import com.betting.entity.Player;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class DataNormalizationServiceTests {

    private final DataNormalizationService dataNormalizer = new DataNormalizationService();

    @Test
    void shouldNormalizePlayerName() {
        String normalizedName = dataNormalizer.normalizePlayerName("  rafaël   NADAL!! ");

        assertThat(normalizedName).isEqualTo("Rafael Nadal");
    }

    @Test
    void shouldReturnEmptyNameWhenRawNameIsNull() {
        String normalizedName = dataNormalizer.normalizePlayerName(null);

        assertThat(normalizedName).isEmpty();
    }

    @Test
    void shouldNormalizePlayerFields() {
        Player player = Player.builder()
                .name("  novak   djokovic ")
                .country(" rs ")
                .dominantHand(" right ")
                .build();

        Player normalizedPlayer = dataNormalizer.normalizePlayer(player);

        assertThat(normalizedPlayer.getName()).isEqualTo("Novak Djokovic");
        assertThat(normalizedPlayer.getCountry()).isEqualTo("RS");
        assertThat(normalizedPlayer.getDominantHand()).isEqualTo("RIGHT");
    }
}
