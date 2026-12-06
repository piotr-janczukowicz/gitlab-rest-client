package io.github.piotr_janczukowicz.gitlab.api.integrations;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectIntegrationsJiraCloudAppServicePayload(
        @Nullable String jiraCloudAppServiceIds,
        @Nullable Boolean jiraCloudAppEnableDeploymentGating,
        @Nullable String jiraCloudAppDeploymentGatingEnvironments,
        @Nullable Boolean useInheritedSettings) {}
