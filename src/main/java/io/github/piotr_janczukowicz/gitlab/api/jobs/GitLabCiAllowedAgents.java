package io.github.piotr_janczukowicz.gitlab.api.jobs;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabCiAllowedAgents(
        @Nullable List<GitLabClusterAgentsAuthorizationsCiAccess> allowedAgents,
        @Nullable GitLabCiAllowedAgentsJob job,
        @Nullable GitLabCiAllowedAgentsPipeline pipeline,
        @Nullable GitLabCiAllowedAgentsProject project,
        @Nullable GitLabCiAllowedAgentsUser user,
        @Nullable GitLabCiAllowedAgentsEnvironment environment) {}
