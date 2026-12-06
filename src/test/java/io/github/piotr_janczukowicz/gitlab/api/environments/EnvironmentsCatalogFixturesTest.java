package io.github.piotr_janczukowicz.gitlab.api.environments;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class EnvironmentsCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenEnvironmentIsCopied() {
        final GitLabEnvironment fixture = EnvironmentsCatalogFixtures.environment();

        assertThat(GitLabEnvironmentBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectEnvironmentsCreatePayloadIsCopied() {
        final GitLabProjectEnvironmentsCreatePayload fixture =
                EnvironmentsCatalogFixtures.projectEnvironmentsCreatePayload();

        assertThat(GitLabProjectEnvironmentsCreatePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectEnvironmentsDeleteReviewAppFilterIsCopied() {
        final GitLabProjectEnvironmentsDeleteReviewAppFilter fixture =
                EnvironmentsCatalogFixtures.projectEnvironmentsDeleteReviewAppFilter();

        assertThat(GitLabProjectEnvironmentsDeleteReviewAppFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectEnvironmentsListFilterIsCopied() {
        final GitLabProjectEnvironmentsListFilter fixture = EnvironmentsCatalogFixtures.projectEnvironmentsListFilter();

        assertThat(GitLabProjectEnvironmentsListFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectEnvironmentsStopPayloadIsCopied() {
        final GitLabProjectEnvironmentsStopPayload fixture =
                EnvironmentsCatalogFixtures.projectEnvironmentsStopPayload();

        assertThat(GitLabProjectEnvironmentsStopPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectEnvironmentsStopStalePayloadIsCopied() {
        final GitLabProjectEnvironmentsStopStalePayload fixture =
                EnvironmentsCatalogFixtures.projectEnvironmentsStopStalePayload();

        assertThat(GitLabProjectEnvironmentsStopStalePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectEnvironmentsUpdatePayloadIsCopied() {
        final GitLabProjectEnvironmentsUpdatePayload fixture =
                EnvironmentsCatalogFixtures.projectEnvironmentsUpdatePayload();

        assertThat(GitLabProjectEnvironmentsUpdatePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }
}
