package io.github.piotr_janczukowicz.gitlab.api.googlecloudintegration;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GoogleCloudIntegrationCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenProjectGoogleCloudIntegrationGetIntegrationsShFilterIsCopied() {
        final GitLabProjectGoogleCloudIntegrationGetIntegrationsShFilter fixture =
                GoogleCloudIntegrationCatalogFixtures.projectGoogleCloudIntegrationGetIntegrationsShFilter();

        assertThat(GitLabProjectGoogleCloudIntegrationGetIntegrationsShFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectGoogleCloudIntegrationGetRunnerDeploymentProjectShFilterIsCopied() {
        final GitLabProjectGoogleCloudIntegrationGetRunnerDeploymentProjectShFilter fixture =
                GoogleCloudIntegrationCatalogFixtures.projectGoogleCloudIntegrationGetRunnerDeploymentProjectShFilter();

        assertThat(GitLabProjectGoogleCloudIntegrationGetRunnerDeploymentProjectShFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }
}
