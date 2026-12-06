package io.github.piotr_janczukowicz.gitlab.api.googlecloudintegration;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireMatches;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNotBlank;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.gitlab.api.GitLabSchemaPatterns;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import java.util.Map;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectGoogleCloudIntegrationGetRunnerDeploymentProjectShFilter(String googleCloudProjectId) {
    public GitLabProjectGoogleCloudIntegrationGetRunnerDeploymentProjectShFilter {
        requireNotBlank(googleCloudProjectId, "googleCloudProjectId");
        requireMatches(googleCloudProjectId, GitLabSchemaPatterns.GOOGLE_CLOUD_PROJECT_ID, "googleCloudProjectId");
    }

    public static GitLabProjectGoogleCloudIntegrationGetRunnerDeploymentProjectShFilter of(
            final String googleCloudProjectId) {
        return GitLabProjectGoogleCloudIntegrationGetRunnerDeploymentProjectShFilterBuilder.builder()
                .googleCloudProjectId(googleCloudProjectId)
                .build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder()
                .text("google_cloud_project_id", googleCloudProjectId)
                .build();
    }
}
