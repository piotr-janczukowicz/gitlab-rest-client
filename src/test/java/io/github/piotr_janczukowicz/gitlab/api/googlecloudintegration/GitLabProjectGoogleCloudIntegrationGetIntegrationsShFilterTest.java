package io.github.piotr_janczukowicz.gitlab.api.googlecloudintegration;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabProjectGoogleCloudIntegrationGetIntegrationsShFilterTest {

    @Test
    void constructor_shouldRefuse_whenGoogleCloudArtifactRegistryProjectIdDoesNotMatchThePattern() {
        final GitLabProjectGoogleCloudIntegrationGetIntegrationsShFilterBuilder builder =
                GitLabProjectGoogleCloudIntegrationGetIntegrationsShFilterBuilder.builder(
                                GitLabProjectGoogleCloudIntegrationGetIntegrationsShFilterBuilder.builder()
                                        .enableGoogleCloudArtifactRegistry(true)
                                        .googleCloudArtifactRegistryProjectId("my-project-123")
                                        .build())
                        .googleCloudArtifactRegistryProjectId("x");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("googleCloudArtifactRegistryProjectId");
    }

    @Test
    void toQueryParameters_shouldHoldEveryGivenParameterUnderItsWireName() {
        final GitLabProjectGoogleCloudIntegrationGetIntegrationsShFilter filter =
                GitLabProjectGoogleCloudIntegrationGetIntegrationsShFilterBuilder.builder()
                        .enableGoogleCloudArtifactRegistry(true)
                        .googleCloudArtifactRegistryProjectId("my-project-123")
                        .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query)
                .containsExactly(
                        Map.entry("enable_google_cloud_artifact_registry", "true"),
                        Map.entry("google_cloud_artifact_registry_project_id", "my-project-123"));
    }

    @Test
    void toQueryParameters_shouldSkipNull_whenOnlyOneParameterIsSet() {
        final GitLabProjectGoogleCloudIntegrationGetIntegrationsShFilter filter =
                GitLabProjectGoogleCloudIntegrationGetIntegrationsShFilterBuilder.builder()
                        .enableGoogleCloudArtifactRegistry(true)
                        .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("enable_google_cloud_artifact_registry", "true"));
    }

    @Test
    void toQueryParameters_shouldBeEmpty_whenNoParameterIsSet() {
        final GitLabProjectGoogleCloudIntegrationGetIntegrationsShFilter filter =
                GitLabProjectGoogleCloudIntegrationGetIntegrationsShFilter.empty();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).isEmpty();
    }
}
