package io.github.piotr_janczukowicz.gitlab.api.unleash;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class UnleashCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenUnleashCallFilterIsCopied() {
        final GitLabUnleashCallFilter fixture = UnleashCatalogFixtures.unleashCallFilter();

        assertThat(GitLabUnleashCallFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUnleashClientFeatureFlagsIsCopied() {
        final GitLabUnleashClientFeatureFlags fixture = UnleashCatalogFixtures.unleashClientFeatureFlags();

        assertThat(GitLabUnleashClientFeatureFlagsBuilder.builder(fixture).build())
                .isEqualTo(fixture);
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
    void builder_shouldEqualTheFixture_whenUnleashFeatureIsCopied() {
        final GitLabUnleashFeature fixture = UnleashCatalogFixtures.unleashFeature();

        assertThat(GitLabUnleashFeatureBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUnleashGetClientFeaturesFilterIsCopied() {
        final GitLabUnleashGetClientFeaturesFilter fixture = UnleashCatalogFixtures.unleashGetClientFeaturesFilter();

        assertThat(GitLabUnleashGetClientFeaturesFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUnleashGetFeaturesFilterIsCopied() {
        final GitLabUnleashGetFeaturesFilter fixture = UnleashCatalogFixtures.unleashGetFeaturesFilter();

        assertThat(GitLabUnleashGetFeaturesFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUnleashRegisterClientPayloadIsCopied() {
        final GitLabUnleashRegisterClientPayload fixture = UnleashCatalogFixtures.unleashRegisterClientPayload();

        assertThat(GitLabUnleashRegisterClientPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }
}
