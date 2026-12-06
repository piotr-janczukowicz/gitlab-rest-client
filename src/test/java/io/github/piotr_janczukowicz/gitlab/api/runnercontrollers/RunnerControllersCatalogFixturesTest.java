package io.github.piotr_janczukowicz.gitlab.api.runnercontrollers;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class RunnerControllersCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenCiRunnerControllerDetailIsCopied() {
        final GitLabCiRunnerControllerDetail fixture = RunnerControllersCatalogFixtures.ciRunnerControllerDetail();

        assertThat(GitLabCiRunnerControllerDetailBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCiRunnerControllerInstanceLevelScopingIsCopied() {
        final GitLabCiRunnerControllerInstanceLevelScoping fixture =
                RunnerControllersCatalogFixtures.ciRunnerControllerInstanceLevelScoping();

        assertThat(GitLabCiRunnerControllerInstanceLevelScopingBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCiRunnerControllerRunnerLevelScopingIsCopied() {
        final GitLabCiRunnerControllerRunnerLevelScoping fixture =
                RunnerControllersCatalogFixtures.ciRunnerControllerRunnerLevelScoping();

        assertThat(GitLabCiRunnerControllerRunnerLevelScopingBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRunnerControllersCreatePayloadIsCopied() {
        final GitLabRunnerControllersCreatePayload fixture =
                RunnerControllersCatalogFixtures.runnerControllersCreatePayload();

        assertThat(GitLabRunnerControllersCreatePayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRunnerControllersUpdatePayloadIsCopied() {
        final GitLabRunnerControllersUpdatePayload fixture =
                RunnerControllersCatalogFixtures.runnerControllersUpdatePayload();

        assertThat(GitLabRunnerControllersUpdatePayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }
}
