package io.github.piotr_janczukowicz.gitlab.api.environments;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabBasicProjectDetails;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabClusterAgent;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabDeployment;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabEnvironmentTier;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabEnvironment(
        @Nullable Long id,
        @Nullable String name,
        @Nullable String slug,
        @Nullable String externalUrl,
        @Nullable Instant createdAt,
        @Nullable Instant updatedAt,
        @Nullable GitLabEnvironmentTier tier,
        @Nullable GitLabBasicProjectDetails project,
        @Nullable GitLabDeployment lastDeployment,
        @Nullable String state,
        @Nullable Instant autoStopAt,
        @Nullable GitLabClusterAgent clusterAgent,
        @Nullable String kubernetesNamespace,
        @Nullable String fluxResourcePath,
        @Nullable String description,
        @Nullable String autoStopSetting) {}
