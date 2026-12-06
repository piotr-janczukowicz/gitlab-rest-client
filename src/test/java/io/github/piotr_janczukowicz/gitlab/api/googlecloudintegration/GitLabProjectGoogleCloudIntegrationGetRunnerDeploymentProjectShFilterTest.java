package io.github.piotr_janczukowicz.gitlab.api.googlecloudintegration;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabProjectGoogleCloudIntegrationGetRunnerDeploymentProjectShFilterTest {

    @Test
    void constructor_shouldRefuseNull_whenGoogleCloudProjectIdIsNull() {
        final GitLabProjectGoogleCloudIntegrationGetRunnerDeploymentProjectShFilterBuilder builder =
                GitLabProjectGoogleCloudIntegrationGetRunnerDeploymentProjectShFilterBuilder.builder(
                                GitLabProjectGoogleCloudIntegrationGetRunnerDeploymentProjectShFilterBuilder.builder()
                                        .googleCloudProjectId("my-project-123")
                                        .build())
                        .googleCloudProjectId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("googleCloudProjectId");
    }

    @Test
    void constructor_shouldRefuseBlank_whenGoogleCloudProjectIdIsBlank() {
        final GitLabProjectGoogleCloudIntegrationGetRunnerDeploymentProjectShFilterBuilder builder =
                GitLabProjectGoogleCloudIntegrationGetRunnerDeploymentProjectShFilterBuilder.builder(
                                GitLabProjectGoogleCloudIntegrationGetRunnerDeploymentProjectShFilterBuilder.builder()
                                        .googleCloudProjectId("my-project-123")
                                        .build())
                        .googleCloudProjectId(" ");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("googleCloudProjectId");
    }

    @Test
    void constructor_shouldRefuse_whenGoogleCloudProjectIdDoesNotMatchThePattern() {
        final GitLabProjectGoogleCloudIntegrationGetRunnerDeploymentProjectShFilterBuilder builder =
                GitLabProjectGoogleCloudIntegrationGetRunnerDeploymentProjectShFilterBuilder.builder(
                                GitLabProjectGoogleCloudIntegrationGetRunnerDeploymentProjectShFilterBuilder.builder()
                                        .googleCloudProjectId("my-project-123")
                                        .build())
                        .googleCloudProjectId("x");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("googleCloudProjectId");
    }

    @Test
    void toQueryParameters_shouldHoldEveryGivenParameterUnderItsWireName() {
        final GitLabProjectGoogleCloudIntegrationGetRunnerDeploymentProjectShFilter filter =
                GitLabProjectGoogleCloudIntegrationGetRunnerDeploymentProjectShFilterBuilder.builder()
                        .googleCloudProjectId("my-project-123")
                        .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("google_cloud_project_id", "my-project-123"));
    }

    @Test
    void toQueryParameters_shouldHoldOnlyTheRequiredParameters_whenBuiltWithOf() {
        final GitLabProjectGoogleCloudIntegrationGetRunnerDeploymentProjectShFilter filter =
                GitLabProjectGoogleCloudIntegrationGetRunnerDeploymentProjectShFilter.of("my-project-123");

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("google_cloud_project_id", "my-project-123"));
    }
}
