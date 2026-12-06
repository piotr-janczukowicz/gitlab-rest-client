package io.github.piotr_janczukowicz.gitlab.api.groupintegrations;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabGroupIntegrationsJiraCloudAppPayload(
        @Nullable String jiraCloudAppServiceIds,
        @Nullable Boolean jiraCloudAppEnableDeploymentGating,
        @Nullable String jiraCloudAppDeploymentGatingEnvironments,
        @Nullable Boolean useInheritedSettings) {}
