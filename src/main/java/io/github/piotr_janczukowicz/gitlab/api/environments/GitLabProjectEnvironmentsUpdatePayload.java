package io.github.piotr_janczukowicz.gitlab.api.environments;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabEnvironmentTier;
import io.github.piotr_janczukowicz.json.OptionalNull;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectEnvironmentsUpdatePayload(
        @Nullable String externalUrl,
        @Nullable GitLabEnvironmentTier tier,
        @Nullable OptionalNull<Long> clusterAgentId,
        @Nullable OptionalNull<String> kubernetesNamespace,
        @Nullable OptionalNull<String> fluxResourcePath,
        @Nullable String description,
        @Nullable GitLabProjectEnvironmentsUpdateAutoStopSetting autoStopSetting) {}
