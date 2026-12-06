package io.github.piotr_janczukowicz.gitlab.api.runnercontrollertokens;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class RunnerControllerTokensCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenCiRunnerControllerTokenIsCopied() {
        final GitLabCiRunnerControllerToken fixture = RunnerControllerTokensCatalogFixtures.ciRunnerControllerToken();

        assertThat(GitLabCiRunnerControllerTokenBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCiRunnerControllerTokenWithTokenIsCopied() {
        final GitLabCiRunnerControllerTokenWithToken fixture =
                RunnerControllerTokensCatalogFixtures.ciRunnerControllerTokenWithToken();

        assertThat(GitLabCiRunnerControllerTokenWithTokenBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRunnerControllerTokensCreatePayloadIsCopied() {
        final GitLabRunnerControllerTokensCreatePayload fixture =
                RunnerControllerTokensCatalogFixtures.runnerControllerTokensCreatePayload();

        assertThat(GitLabRunnerControllerTokensCreatePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }
}
