package io.github.piotr_janczukowicz.gitlab.api.runners;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class RunnersCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenCiJobBasicWithProjectIsCopied() {
        final GitLabCiJobBasicWithProject fixture = RunnersCatalogFixtures.ciJobBasicWithProject();

        assertThat(GitLabCiJobBasicWithProjectBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCiJobRouterDiscoveryInformationIsCopied() {
        final GitLabCiJobRouterDiscoveryInformation fixture = RunnersCatalogFixtures.ciJobRouterDiscoveryInformation();

        assertThat(GitLabCiJobRouterDiscoveryInformationBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCiRunnerDetailsIsCopied() {
        final GitLabCiRunnerDetails fixture = RunnersCatalogFixtures.ciRunnerDetails();

        assertThat(GitLabCiRunnerDetailsBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenInstanceRunnersCreateInfoIsCopied() {
        final GitLabInstanceRunnersCreateInfo fixture = RunnersCatalogFixtures.instanceRunnersCreateInfo();

        assertThat(GitLabInstanceRunnersCreateInfoBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenInstanceRunnersCreatePayloadIsCopied() {
        final GitLabInstanceRunnersCreatePayload fixture = RunnersCatalogFixtures.instanceRunnersCreatePayload();

        assertThat(GitLabInstanceRunnersCreatePayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenInstanceRunnersDeleteFilterIsCopied() {
        final GitLabInstanceRunnersDeleteFilter fixture = RunnersCatalogFixtures.instanceRunnersDeleteFilter();

        assertThat(GitLabInstanceRunnersDeleteFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenInstanceRunnersDeleteManagerFilterIsCopied() {
        final GitLabInstanceRunnersDeleteManagerFilter fixture =
                RunnersCatalogFixtures.instanceRunnersDeleteManagerFilter();

        assertThat(GitLabInstanceRunnersDeleteManagerFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenInstanceRunnersGetFilterIsCopied() {
        final GitLabInstanceRunnersGetFilter fixture = RunnersCatalogFixtures.instanceRunnersGetFilter();

        assertThat(GitLabInstanceRunnersGetFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenInstanceRunnersListAllFilterIsCopied() {
        final GitLabInstanceRunnersListAllFilter fixture = RunnersCatalogFixtures.instanceRunnersListAllFilter();

        assertThat(GitLabInstanceRunnersListAllFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenInstanceRunnersListFilterIsCopied() {
        final GitLabInstanceRunnersListFilter fixture = RunnersCatalogFixtures.instanceRunnersListFilter();

        assertThat(GitLabInstanceRunnersListFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenInstanceRunnersListJobsFilterIsCopied() {
        final GitLabInstanceRunnersListJobsFilter fixture = RunnersCatalogFixtures.instanceRunnersListJobsFilter();

        assertThat(GitLabInstanceRunnersListJobsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenInstanceRunnersResetAuthenticationTokenInfoIsCopied() {
        final GitLabInstanceRunnersResetAuthenticationTokenInfo fixture =
                RunnersCatalogFixtures.instanceRunnersResetAuthenticationTokenInfo();

        assertThat(GitLabInstanceRunnersResetAuthenticationTokenInfoBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenInstanceRunnersResetAuthenticationTokenInfoConfigIsCopied() {
        final GitLabInstanceRunnersResetAuthenticationTokenInfoConfig fixture =
                RunnersCatalogFixtures.instanceRunnersResetAuthenticationTokenInfoConfig();

        assertThat(GitLabInstanceRunnersResetAuthenticationTokenInfoConfigBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenInstanceRunnersResetAuthenticationTokenPayloadIsCopied() {
        final GitLabInstanceRunnersResetAuthenticationTokenPayload fixture =
                RunnersCatalogFixtures.instanceRunnersResetAuthenticationTokenPayload();

        assertThat(GitLabInstanceRunnersResetAuthenticationTokenPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenInstanceRunnersUpdatePayloadIsCopied() {
        final GitLabInstanceRunnersUpdatePayload fixture = RunnersCatalogFixtures.instanceRunnersUpdatePayload();

        assertThat(GitLabInstanceRunnersUpdatePayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenInstanceRunnersVerifyInfoIsCopied() {
        final GitLabInstanceRunnersVerifyInfo fixture = RunnersCatalogFixtures.instanceRunnersVerifyInfo();

        assertThat(GitLabInstanceRunnersVerifyInfoBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenInstanceRunnersVerifyInfoConfigIsCopied() {
        final GitLabInstanceRunnersVerifyInfoConfig fixture = RunnersCatalogFixtures.instanceRunnersVerifyInfoConfig();

        assertThat(GitLabInstanceRunnersVerifyInfoConfigBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenInstanceRunnersVerifyPayloadIsCopied() {
        final GitLabInstanceRunnersVerifyPayload fixture = RunnersCatalogFixtures.instanceRunnersVerifyPayload();

        assertThat(GitLabInstanceRunnersVerifyPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectRunnersCreatePayloadIsCopied() {
        final GitLabProjectRunnersCreatePayload fixture = RunnersCatalogFixtures.projectRunnersCreatePayload();

        assertThat(GitLabProjectRunnersCreatePayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectRunnersListFilterIsCopied() {
        final GitLabProjectRunnersListFilter fixture = RunnersCatalogFixtures.projectRunnersListFilter();

        assertThat(GitLabProjectRunnersListFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }
}
