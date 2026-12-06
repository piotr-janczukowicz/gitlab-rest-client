package io.github.piotr_janczukowicz.gitlab.api.unleash;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class UnleashCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenUnleashCallClientFeaturesFilterIsCopied() {
        final GitLabUnleashCallClientFeaturesFilter fixture = UnleashCatalogFixtures.unleashCallClientFeaturesFilter();

        assertThat(GitLabUnleashCallClientFeaturesFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUnleashCallFeaturesFilterIsCopied() {
        final GitLabUnleashCallFeaturesFilter fixture = UnleashCatalogFixtures.unleashCallFeaturesFilter();

        assertThat(GitLabUnleashCallFeaturesFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUnleashCallFilterIsCopied() {
        final GitLabUnleashCallFilter fixture = UnleashCatalogFixtures.unleashCallFilter();

        assertThat(GitLabUnleashCallFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUnleashCreateClientMetricPayloadIsCopied() {
        final GitLabUnleashCreateClientMetricPayload fixture =
                UnleashCatalogFixtures.unleashCreateClientMetricPayload();

        assertThat(GitLabUnleashCreateClientMetricPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUnleashRegisterClientPayloadIsCopied() {
        final GitLabUnleashRegisterClientPayload fixture = UnleashCatalogFixtures.unleashRegisterClientPayload();

        assertThat(GitLabUnleashRegisterClientPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }
}
