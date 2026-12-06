package io.github.piotr_janczukowicz.gitlab.api.protectedcontainerregistry;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabContainerRegistryRuleCreatePayload(
        String repositoryPathPattern,
        @Nullable GitLabContainerRegistryRuleCreateMinimumAccessLevelForPush minimumAccessLevelForPush,
        @Nullable GitLabContainerRegistryRuleCreateMinimumAccessLevelForDelete minimumAccessLevelForDelete) {
    public GitLabContainerRegistryRuleCreatePayload {
        requireNonNull(repositoryPathPattern, "repositoryPathPattern");
        if (minimumAccessLevelForPush == null && minimumAccessLevelForDelete == null) {
            throw new IllegalArgumentException(
                    "at least one of minimumAccessLevelForPush or minimumAccessLevelForDelete is required");
        }
    }
}
