package io.github.piotr_janczukowicz.gitlab.api.environments;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabEnvironmentTier;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectEnvironmentsCreatePayload(
        String name,
        @Nullable String externalUrl,
        @Nullable GitLabEnvironmentTier tier,
        @Nullable Long clusterAgentId,
        @Nullable String kubernetesNamespace,
        @Nullable String fluxResourcePath,
        @Nullable String description,
        @Nullable GitLabProjectEnvironmentsCreateAutoStopSetting autoStopSetting) {
    public GitLabProjectEnvironmentsCreatePayload {
        requireNonNull(name, "name");
    }
}
