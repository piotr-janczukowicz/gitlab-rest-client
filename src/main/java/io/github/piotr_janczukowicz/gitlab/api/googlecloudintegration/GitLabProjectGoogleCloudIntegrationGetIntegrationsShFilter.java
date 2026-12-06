package io.github.piotr_janczukowicz.gitlab.api.googlecloudintegration;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireMatches;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.gitlab.api.GitLabSchemaPatterns;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectGoogleCloudIntegrationGetIntegrationsShFilter(
        @Nullable Boolean enableGoogleCloudArtifactRegistry,
        @Nullable String googleCloudArtifactRegistryProjectId) {
    public GitLabProjectGoogleCloudIntegrationGetIntegrationsShFilter {
        requireMatches(
                googleCloudArtifactRegistryProjectId,
                GitLabSchemaPatterns.GOOGLE_CLOUD_PROJECT_ID,
                "googleCloudArtifactRegistryProjectId");
    }

    public static GitLabProjectGoogleCloudIntegrationGetIntegrationsShFilter empty() {
        return GitLabProjectGoogleCloudIntegrationGetIntegrationsShFilterBuilder.builder()
                .build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder()
                .value("enable_google_cloud_artifact_registry", enableGoogleCloudArtifactRegistry)
                .text("google_cloud_artifact_registry_project_id", googleCloudArtifactRegistryProjectId)
                .build();
    }
}
